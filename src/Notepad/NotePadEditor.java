package Notepad;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class NotePadEditor extends JFrame implements ActionListener {

    JFrame jf;
    String title = "Untitled - Notepad";
    JMenuBar menubar;
    JMenu file,edit,format,help;
    JMenuItem neww,open,save,saveas,exit;
    JMenuItem cut,copy,paste,delete;
    JMenuItem font,fontColor,textareaColor;
    JTextArea textArea;

    NotePadEditor(){

        try{
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }

        Image icon = Toolkit.getDefaultToolkit().getImage("out\\production\\icon\\notepad-icon-.png");
        JFrame jf = new JFrame(title);
        jf.setSize(500,500);
        jf.setIconImage(icon);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        menubar =new JMenuBar();
        jf.setJMenuBar(menubar);


        file = new JMenu("File");

        neww = new JMenuItem("New");
        neww.addActionListener(this);
        file.add(neww);

        open = new JMenuItem("Open");
        open.addActionListener(this);
        file.add(open);

        save = new JMenuItem("Save");
        save.addActionListener(this);
        file.add(save);

        saveas = new JMenuItem("Saveas");
        saveas.addActionListener(this);
        file.add(saveas);

        exit = new JMenuItem("Exit");
        exit.addActionListener(this);
        file.add(exit);


        edit = new JMenu("Edit");

        cut = new JMenuItem("Cut");
        cut.addActionListener(this);
        edit.add(cut);

        copy = new JMenuItem("Copy");
        copy.addActionListener(this);
        edit.add(copy);

        paste = new JMenuItem("Paste");
        paste.addActionListener(this);
        edit.add(paste);

        delete = new JMenuItem("Delete");
        delete.addActionListener(this);
        edit.add(delete);


        format = new JMenu("Format");

        font = new JMenuItem("Font");
        font.addActionListener(this);
        format.add(font);

        fontColor = new JMenuItem("Font Color");
        fontColor.addActionListener(this);
        format.add(fontColor);

        textareaColor = new JMenuItem("Textarea Color");
        textareaColor.addActionListener(this);
        format.add(textareaColor);

        help = new JMenu("Help");

        menubar.add(file);
        menubar.add(edit);
        menubar.add(format);
        menubar.add(help);

        textArea = new JTextArea();
        JScrollPane Scroll = new JScrollPane(textArea);
        Scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        Scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);
        jf.add(Scroll);


        jf.setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();

        if (src == neww) {
            textArea.setText("");
            jf.setTitle("Untitled - Notepad");
        }
        else if (src == exit) {
            System.exit(0);
        }
        else if (src == cut) {
            textArea.cut();
        }
        else if (src == copy) {
            textArea.copy();
        }
        else if (src == paste) {
            textArea.paste();
        }
        else if (src == delete) {
            textArea.replaceSelection("");
        }
        else if (src == fontColor) {
            Color c = JColorChooser.showDialog(jf, "Choose Font Color", Color.BLACK);
            if (c != null) {
                textArea.setForeground(c);
            }
        }
        else if (src == textareaColor) {
            Color c = JColorChooser.showDialog(jf, "Choose Background Color", Color.WHITE);
            if (c != null) {
                textArea.setBackground(c);
            }
        }else if (src == font) {
            Font current = textArea.getFont();
            Font newFont = new Font("Arial", Font.BOLD, current.getSize() + 2);
            textArea.setFont(newFont);
        }else if (src == save) {
            JFileChooser chooser = new JFileChooser();
            int option = chooser.showSaveDialog(jf);

            if (option == JFileChooser.APPROVE_OPTION) {
                try {
                    java.io.FileWriter fw = new java.io.FileWriter(chooser.getSelectedFile());
                    fw.write(textArea.getText());
                    fw.close();
                } catch (Exception ex) {
                    ex.printStackTrace();
                }
            }
        }
    }

    public static void main(String[] args){
        new NotePadEditor();
    }
}






