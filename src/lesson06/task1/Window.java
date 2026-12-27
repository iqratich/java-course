package lesson06.task1;

import javax.swing.*;
import java.util.concurrent.Callable;
import java.util.function.Consumer;

public abstract class Window extends JFrame {
    protected Window(String title) {
        super(title);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationByPlatform(true);
    }

    // Диск и сеть работают в фоне, компоненты Swing обновляются в потоке событий.
    protected <T> void runAsync(Callable<T> task, Consumer<T> success, Consumer<Boolean> finish) {
        Thread.startVirtualThread(() -> {
            try {
                T result = task.call();
                SwingUtilities.invokeLater(() -> { success.accept(result); finish.accept(true); });
            } catch (Exception e) {
                SwingUtilities.invokeLater(() -> JOptionPane.showMessageDialog(this,
                        e.getMessage(), "Ошибка", JOptionPane.ERROR_MESSAGE));
                SwingUtilities.invokeLater(() -> finish.accept(false));
            }
        });
    }
}
