package playerslist;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;

public class PlayersChooserFrame extends JFrame
{
    private DefaultListModel<String> playersModel, teamModel;
    private JList<String> playersList, teamList;

    private JButton resetButton, saveButton;
    private JButton takeButton, returnButton, takeAllButton, returnAllButton;

    public PlayersChooserFrame()
    {
        super("Players List");
        setSize(500, 500);
        setLocation(200, 100);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createMenubar();
        createToolbar();
        createListsPanel();
        createToolbarListeners();
        createButtonsListeners();
    }

    private void createMenubar()
    {
        JMenuBar menubar = new JMenuBar();
        setJMenuBar(menubar);

        JMenu fileMenu = new JMenu("File");
        menubar.add(fileMenu);

        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.setAccelerator(KeyStroke.getKeyStroke(KeyEvent.VK_ESCAPE, 0));
        exitItem.addActionListener(e -> {
            int option = JOptionPane.showConfirmDialog(this,
                "Are you sure you want to quit?", "Confirm quit",
                JOptionPane.OK_CANCEL_OPTION,
                JOptionPane.QUESTION_MESSAGE);
            if (option == JOptionPane.OK_OPTION) System.exit(0);
        });
        fileMenu.add(exitItem);
    }

    private void createToolbar()
    {
        saveButton = new JButton("Save");
        resetButton = new JButton("Reset");

        JPanel toolbar = new JPanel(new FlowLayout());
        toolbar.setBorder(BorderFactory.createLineBorder(Color.BLACK));
        toolbar.add(saveButton);
        toolbar.add(resetButton);

        add(toolbar, BorderLayout.NORTH);
    }

    private void createListsPanel()
    {
        playersModel = new DefaultListModel<>();
        for (String player : PlayersBase.getPlayers())
        {
            playersModel.addElement(player);
        }
        teamModel = new DefaultListModel<>();

        playersList = new JList<>(playersModel);
        playersList.setToolTipText("Доступные игроки");
        playersList.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        teamList = new JList<>(teamModel);
        teamList.setToolTipText("Выбранные игроки");
        teamList.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        JPanel panel = new JPanel(new GridLayout(1, 3));
        panel.add(new JScrollPane(playersList));
        panel.add(createButtonsPanel());
        panel.add(new JScrollPane(teamList));

        add(panel, BorderLayout.CENTER);
    }

    private JPanel createButtonsPanel()
    {
        JPanel buttonsPanel = new JPanel(new GridLayout(4, 1));
        buttonsPanel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

        takeButton      = new JButton(">");
        takeAllButton   = new JButton(">>");
        returnButton    = new JButton("<");
        returnAllButton = new JButton("<<");

        takeButton.setToolTipText("Добавить выделенных игроков");
        takeAllButton.setToolTipText("Добавить всех игроков");
        returnButton.setToolTipText("Вернуть выделенных игроков");
        returnAllButton.setToolTipText("Вернуть всех игроков");

        buttonsPanel.add(takeButton);
        buttonsPanel.add(takeAllButton);
        buttonsPanel.add(returnButton);
        buttonsPanel.add(returnAllButton);

        return buttonsPanel;
    }

    private void createButtonsListeners()
    {
        takeButton.addActionListener(e ->
        {
            List<String> selection = playersList.getSelectedValuesList();
            if (selection.isEmpty()) return;
            for (String player : selection) {
                teamModel.addElement(player);
                playersModel.removeElement(player);
            }
        });

        returnButton.addActionListener(e ->
        {
            List<String> selection = teamList.getSelectedValuesList();
            if (selection.isEmpty()) return;
            for (String player : selection)
            {
                playersModel.addElement(player);
                teamModel.removeElement(player);
            }
        });

        takeAllButton.addActionListener(e ->
        {
            List<String> all = Collections.list(playersModel.elements());
            for (String s : all) teamModel.addElement(s);
            playersModel.removeAllElements();
        });

        returnAllButton.addActionListener(e ->
        {
            List<String> all = Collections.list(teamModel.elements());
            for (String s : all) playersModel.addElement(s);
            teamModel.removeAllElements();
        });
    }

    private void createToolbarListeners()
    {
        saveButton.addActionListener(e ->
        {
            StringBuilder all = new StringBuilder();
            Enumeration<String> elements = teamModel.elements();
            while (elements.hasMoreElements())
            {
                all.append(elements.nextElement()).append("\n");
            }
            JOptionPane.showMessageDialog(this, all.toString(),
                                          "Выбраны следующие игроки:",
                                          JOptionPane.INFORMATION_MESSAGE);
        });

        resetButton.addActionListener(e ->
        {
            teamModel.removeAllElements();
            playersModel.removeAllElements();
            for (String player : PlayersBase.getPlayers())
            {
                playersModel.addElement(player);
            }
        });
    }
}