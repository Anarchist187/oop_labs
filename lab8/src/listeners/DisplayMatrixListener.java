package listeners;

import model.IMatrixListener;
import model.Matrix;
import javax.swing.JTextArea;

public class DisplayMatrixListener extends JTextArea implements IMatrixListener
{
    @Override
    public void matrixUpdated(Matrix matrix)
    {
        StringBuilder text = new StringBuilder();
        for (int i = 0; i < matrix.getSize(); i++)
        {
            for (int j = 0; j < matrix.getSize(); j++)
            {
                text.append(matrix.getValue(i, j)).append(" ");
            }
            text.append("\n");
        }
        setText(text.toString());
    }
}