package ui;

import generators.IGenerator;
import listeners.DisplayMatrixListener;
import model.IMatrixListener;
import model.Matrix;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainFrame extends JFrame
{
    public MainFrame()
    {
        setTitle("Демонстрация паттернов проектирования");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 600);
        setLayout(new BorderLayout());

        Matrix matrix = new Matrix();

        JComboBox<String> combo = new JComboBox<>();
        for (IGenerator g : MatrixData.generators)
        {
            combo.addItem(g.getName());
        }
        add(combo, BorderLayout.NORTH);

        JPanel listenersPanel = new JPanel(new GridLayout(0, 1));
        JScrollPane scroll = new JScrollPane(listenersPanel);
        add(scroll, BorderLayout.CENTER);

        for (IMatrixListener listener : MatrixData.listeners)
        {
            if (listener instanceof DisplayMatrixListener) continue;
            if (listener instanceof JTextArea)
            {
                listenersPanel.add((JTextArea) listener);
            }
            matrix.addListener(listener);
        }

        DisplayMatrixListener display = new DisplayMatrixListener();
        display.setRows(10);
        display.setColumns(30);
        matrix.addListener(display);
        add(display, BorderLayout.SOUTH);

        combo.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e)
            {
                matrix.setGenerator(MatrixData.generators[combo.getSelectedIndex()]);
                matrix.update();
            }
        });

        matrix.setGenerator(MatrixData.generators[0]);
        matrix.update();

        setVisible(true);
    }
}
