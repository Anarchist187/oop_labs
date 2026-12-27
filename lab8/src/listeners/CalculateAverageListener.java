package listeners;

import model.Matrix;

public class CalculateAverageListener extends AbstractTextMatrixListener
{
    long sum;
    int count;

    @Override
    protected void initialization(Matrix matrix)
    {
        sum = 0;
        count = 0;
    }

    @Override
    protected void nextStep(Matrix matrix, int i, int j)
    {
        sum += matrix.getValue(i, j);
        count++;
    }

    @Override
    protected void finalization(Matrix matrix)
    {
        double avg = count == 0 ? 0 : (double) sum / count;
        setText(String.format("Avg=%.2f", avg));
    }
}
