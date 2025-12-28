package u1_graphics;

import javax.swing.*;

public class MenuBarExp extends JFrame{
    public MenuBarExp(){
        JFrame frame = new JFrame("Menu Bar");
        frame.setSize(1000,1000);
        JLabel label = new JLabel("Menu");
        //JPanel panel = new JPanel();

        //MenuBar
        JMenuBar menuBar = new JMenuBar();

        //MenuOptions
        JMenu editMenu = new JMenu("Edit");
        JMenu saveMenu = new JMenu("File");
        JMenu helpMenu = new JMenu("Help");

        //SubMenus
        JMenuItem cut = new JMenuItem("Cut");
        JMenuItem copy = new JMenuItem("Copy");

        JMenuItem paste = new JMenuItem("Paste");
        JMenuItem thisFile = new JMenuItem("This File");
        JMenuItem newFile = new JMenuItem("New File");

        //MenuAddition
        editMenu.add(cut);
        editMenu.add(copy);
        editMenu.add(paste);
        saveMenu.add(thisFile);
        saveMenu.add(newFile);

        menuBar.add(saveMenu);
        menuBar.add(editMenu);
        menuBar.add(helpMenu);


        frame.add(label);
        frame.setJMenuBar(menuBar);
        frame.setVisible(true);
    }
    public static void invoke(){
        new MenuBarExp();
    }
}
