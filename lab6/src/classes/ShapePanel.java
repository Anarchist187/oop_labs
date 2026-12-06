package lab6.src.classes;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class ShapePanel extends JPanel
{
    private final List<MovingShape> shapes = new CopyOnWriteArrayList<>();

    public ShapePanel()
    {
        setBackground(Color.DARK_GRAY);
    }

    public void addShape(MovingShape shape)
    {
        shapes.add(shape);
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        for (MovingShape s : shapes)
        {
            g2.setColor(s.getColor());
            g2.fillOval(s.getX(), s.getY(), s.getSize(), s.getSize());
        }
    }
}