package model;

import generators.IGenerator;
import java.util.ArrayList;

public class Matrix
{
    final private int size = 10;
    private long[][] contents;
    private IGenerator generator;

    private ArrayList<IMatrixListener> listeners = new ArrayList<>();

    public int getSize()
    {
        return size;
    }

    public void setGenerator(IGenerator generator)
    {
        this.generator = generator;
    }

    public void addListener(IMatrixListener listener)
    {
        listeners.add(listener);
    }

    private void notifyAboutUpdate()
    {
        for (IMatrixListener listener : listeners)
        {
            listener.matrixUpdated(this);
        }
    }

    public void update()
    {
        contents = new long[size][size];
        for (int i = 0; i < size; i++)
        {
            for (int j = 0; j < size; j++)
            {
                contents[i][j] = generator.getElement(i, j, size);
            }
        }
        notifyAboutUpdate();
    }

    public long getValue(int i, int j)
    {
        return contents[i][j];
    }
}