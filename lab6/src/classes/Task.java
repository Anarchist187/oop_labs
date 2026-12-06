package lab6.src.classes;

import javax.swing.*;
import java.awt.*;

public class Task {
    public static void main(String[] args)
    {

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Многопоточная анимация");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(800, 600);
            frame.setLocationRelativeTo(null);

            ShapePanel panel = new ShapePanel();
            frame.add(panel);
            frame.setVisible(true);

            panel.setLayout(null);

            MovingShape ball1 = new MovingShape(panel, "Ball-1",
                    100, 100, 60, Color.WHITE);
            MovingShape ball2 = new MovingShape(panel, "Ball-2",
                    300, 200, 40, Color.ORANGE);
            MovingShape ball3 = new MovingShape(panel, "Ball-3",
                    500, 300, 80, Color.GREEN);
            MovingShape ball4 = new MovingShape(panel, "Ball-4",
                    200, 400, 30, Color.CYAN);

            panel.addShape(ball1);
            panel.addShape(ball2);
            panel.addShape(ball3);
            panel.addShape(ball4);

            ball1.start();
            ball2.start();
            ball3.start();
            ball4.start();
        });
    }
}
