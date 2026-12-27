package generators;

public class BorderRandomGenerator implements IGenerator
{
    @Override
    public String getName()
    { 
        return "Случайная по краям";
    }

    @Override
    public long getElement(int i, int j, int size)
    {
        boolean isBorder = (i == 0 || j == 0 || i == size - 1 || j == size - 1);
        return isBorder ? (long) Math.floor(Math.random() * 100) : 0;
    }
}
