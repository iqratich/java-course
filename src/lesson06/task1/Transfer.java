package lesson06.task1;

import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import javax.swing.ImageIcon;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.*;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.UUID;

public class Transfer {
    public static final int PORT = 5050;
    public static final Path DIRECTORY = Path.of("images");
    private static final long MAX_SIZE = 20 * 1024 * 1024;

    private static void checkSize(long size) throws IOException {
        if (size <= 0 || size > MAX_SIZE) {
            throw new IOException("Допустимый размер файла — от 1 байта до 20 МиБ");
        }
    }

    private record Picture(BufferedImage image, String extension) {}

    private static Picture read(Path file) throws IOException {
        checkSize(Files.size(file));
        try (ImageInputStream input = ImageIO.createImageInputStream(file.toFile())) {
            if (input == null) throw new IOException("Не удалось открыть файл");
            var readers = ImageIO.getImageReaders(input);
            if (!readers.hasNext()) throw new IOException("Неизвестный формат изображения");
            ImageReader reader = readers.next();
            try {
                reader.setInput(input);
                long pixels = (long) reader.getWidth(0) * reader.getHeight(0);
                if (pixels > 16_000_000) throw new IOException("Изображение больше 16 Мп");
                String extension = switch (reader.getFormatName().toLowerCase(java.util.Locale.ROOT)) {
                    case "jpeg", "jpg" -> "jpg";
                    case "png" -> "png";
                    case "gif" -> "gif";
                    case "bmp" -> "bmp";
                    default -> throw new IOException("Нужен JPEG, PNG, GIF или BMP");
                };
                return new Picture(reader.read(0), extension);
            } finally {
                reader.dispose();
            }
        }
    }

    public static ImageIcon preview(Path file, int width, int height) throws IOException {
        BufferedImage image = read(file).image();
        double scale = Math.min((double) width / image.getWidth(), (double) height / image.getHeight());
        if (scale >= 1) return new ImageIcon(image);
        return new ImageIcon(image.getScaledInstance(Math.max(1, (int) (image.getWidth() * scale)),
                Math.max(1, (int) (image.getHeight() * scale)), Image.SCALE_SMOOTH));
    }

    public static String send(String host, Path file) throws IOException {
        long size = Files.size(file);
        checkSize(size);
        try (Socket socket = new Socket(); InputStream data = Files.newInputStream(file)) {
            socket.connect(new InetSocketAddress(host, PORT), 5000);
            socket.setSoTimeout(30000);
            DataOutputStream out = new DataOutputStream(socket.getOutputStream());
            out.writeLong(size);
            data.transferTo(out);
            socket.shutdownOutput();
            DataInputStream reply = new DataInputStream(socket.getInputStream());
            if (!reply.readBoolean()) throw new IOException(reply.readUTF());
            return reply.readUTF();
        }
    }

    private static Path save(DataInputStream in) throws IOException {
        long remaining = in.readLong();
        checkSize(remaining);
        Path temp = Files.createTempFile(DIRECTORY, "upload-", ".part");
        try {
            try (OutputStream out = Files.newOutputStream(temp)) {
                byte[] buffer = new byte[8192];
                while (remaining > 0) {
                    int count = in.read(buffer, 0, (int) Math.min(remaining, buffer.length));
                    if (count < 0) throw new EOFException("Передача прервана");
                    out.write(buffer, 0, count);
                    remaining -= count;
                }
            }
            String name = UUID.randomUUID() + "." + read(temp).extension();
            return Files.move(temp, DIRECTORY.resolve(name));
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    public static void receive(Socket socket, Runnable refresh) throws IOException {
        socket.setSoTimeout(30000);
        DataOutputStream reply = new DataOutputStream(socket.getOutputStream());
        Path saved;
        try {
            saved = save(new DataInputStream(socket.getInputStream()));
        } catch (IOException e) {
            reply.writeBoolean(false);
            reply.writeUTF("Файл отклонён: " + e.getMessage());
            return;
        }
        refresh.run();
        reply.writeBoolean(true);
        reply.writeUTF(saved.getFileName().toString());
    }
}
