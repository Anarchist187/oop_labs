package lab6.src.classes;

import java.awt.Color;
import java.util.Random;

public class MovingShape extends Thread
{
    private final ShapePanel panel;
    private final int size;
    private final Color color;

    private int x;
    private int y;
    private int dx;
    private int dy;

    private static final Random RND = new Random();

    public MovingShape(ShapePanel panel, String name,
                       int startX, int startY, int size, Color color)
    {
        super(name);
        this.panel = panel;
        this.x = startX;
        this.y = startY;
        this.size = size;
        this.color = color;

        this.dx = RND.nextInt(7) - 3;
        this.dy = RND.nextInt(7) - 3;
        if (dx == 0) dx = 1;
        if (dy == 0) dy = -1;
    }

    public int getX()
    {
        return x;
    }
    public int getY()
    {
        return y;
    }
    public int getSize()
    {
        return size;
    }
    public Color getColor()
    {
        return color;
    }

    @Override
    public void run()
    {
        while (!Thread.currentThread().isInterrupted())
        {
            x += dx;
            y += dy;

            int panelW = panel.getWidth();
            int panelH = panel.getHeight();

            if (x <= 0 || x + size >= panelW)
            {
                dx = -dx;
                x = Math.max(0, Math.min(x, panelW - size));
            }
            if (y <= 0 || y + size >= panelH)
            {
                dy = -dy;
                y = Math.max(0, Math.min(y, panelH - size));
            }

            panel.repaint();

            try
            {
                Thread.sleep(16);
            }
            catch (InterruptedException e)
            {
                Thread.currentThread().interrupt();
                return;
            }
        }
    }
}