package lesson06;
import lesson06.task1.Transfer;
import lesson06.task1.Window;

import javax.swing.*;
import java.awt.BorderLayout;
import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.file.Files;
import java.nio.file.Path;

public class Server extends Window {
    private final JList<String> files = new JList<>();
    private final JLabel status = new JLabel("Запуск…");

    private Server() {
        super("Полученные изображения");
        setSize(440, 420);
        add(new JScrollPane(files));
        add(status, BorderLayout.SOUTH);
        files.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        files.addListSelectionListener(event -> {
            String name = files.getSelectedValue();
            if (event.getValueIsAdjusting() || name == null) return;
            files.clearSelection();
            runAsync(() -> Transfer.preview(Transfer.DIRECTORY.resolve(name), 900, 650), icon -> {
                JFrame frame = new JFrame(name);
                frame.setDefaultCloseOperation(DISPOSE_ON_CLOSE);
                frame.add(new JLabel(icon));
                frame.pack();
                frame.setLocationByPlatform(true);
                frame.setVisible(true);
            }, success -> {});
        });
    }

    private synchronized void refresh() {
        try (var paths = Files.list(Transfer.DIRECTORY)) {
            String[] names = paths.filter(Files::isRegularFile)
                    .map(path -> path.getFileName().toString())
                    .filter(name -> !name.endsWith(".part"))
                    .sorted().toArray(String[]::new);
            SwingUtilities.invokeLater(() -> files.setListData(names));
        } catch (IOException e) {
            SwingUtilities.invokeLater(() -> status.setText(e.getMessage()));
        }
    }

    private void listen() {
        try (ServerSocket server = new ServerSocket(Transfer.PORT)) {
            Files.createDirectories(Transfer.DIRECTORY);
            refresh();
            SwingUtilities.invokeLater(() -> status.setText("Порт " + Transfer.PORT + " · ожидание файлов"));
            while (true) {
                Socket client = server.accept();
                Thread.startVirtualThread(() -> {
                    try (client) {
                        Transfer.receive(client, this::refresh);
                    } catch (IOException e) {
                        System.err.println("Ошибка соединения: " + e.getMessage());
                    }
                });
            }
        } catch (IOException e) {
            SwingUtilities.invokeLater(() -> status.setText("Сервер остановлен: " + e.getMessage()));
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Server server = new Server();
            server.setVisible(true);
            Thread.startVirtualThread(server::listen);
        });
    }
}
