package playerslist;

import javax.swing.SwingUtilities;

public class Starter
{
    public static void main(String[] args) 
    {
        SwingUtilities.invokeLater(() -> 
        {
            PlayersChooserFrame frame = new PlayersChooserFrame();
            frame.setVisible(true);
        });
    }
}