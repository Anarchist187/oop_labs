package ui;

import generators.*;
import listeners.*;
import model.IMatrixListener;

public class MatrixData
{
    public static IGenerator[] generators =
    {
        new ZeroGenerator(),
        new IdentityGenerator(),
        new DiagonalGenerator(),
        new RandomGenerator(),
        new BorderRandomGenerator()
    };

    public static IMatrixListener[] listeners =
    {
        new DisplayMatrixListener(),
        new CalculateMaxListener(),
        new CalculateSumListener(),
        new CalculateTraceListener(),
        new CalculateAverageListener()
    };
}