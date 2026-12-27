package lesson06.task1;

import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;
import java.awt.BorderLayout;
import java.nio.file.Path;

public class Main extends Window {
    private final JButton choose = new JButton("Выбрать файл");
    private final JButton send = new JButton("Отправить");
    private final JLabel preview = new JLabel("Выберите изображение", SwingConstants.CENTER);
    private final JLabel status = new JLabel(" ");
    private Path selected;

    private Main(String host) {
        super("Отправка изображений — " + host);
        JPanel buttons = new JPanel();
        buttons.add(choose);
        buttons.add(send);
        add(buttons, BorderLayout.NORTH);
        add(preview);
        add(status, BorderLayout.SOUTH);
        setSize(640, 500);
        send.setEnabled(false);
        choose.addActionListener(event -> selectFile());
        send.addActionListener(event -> {
            busy("Отправка…");
            runAsync(() -> Transfer.send(host, selected),
                    name -> status.setText("Сохранено: " + name), this::ready);
        });
    }

    private void busy(String message) {
        status.setText(message);
        choose.setEnabled(false);
        send.setEnabled(false);
    }

    private void ready(boolean success) {
        choose.setEnabled(true);
        send.setEnabled(selected != null);
        if (!success) status.setText("Операция не выполнена");
    }

    private void selectFile() {
        JFileChooser dialog = new JFileChooser();
        dialog.setFileFilter(new FileNameExtensionFilter("Изображения", "png", "jpg", "jpeg", "gif", "bmp"));
        if (dialog.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) return;
        Path file = dialog.getSelectedFile().toPath();
        busy("Чтение…");
        selected = null;
        preview.setIcon(null);
        runAsync(() -> Transfer.preview(file, 600, 370), icon -> {
            selected = file;
            preview.setText(null);
            preview.setIcon(icon);
            status.setText(file.getFileName().toString());
        }, this::ready);
    }

    public static void main(String[] args) {
        String host = args.length == 0 ? "localhost" : args[0];
        SwingUtilities.invokeLater(() -> new Main(host).setVisible(true));
    }
}
