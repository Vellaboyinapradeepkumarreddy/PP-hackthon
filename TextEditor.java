package text.editor;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class TextEditor extends JFrame implements ActionListener {

    // Frontend components
    JTextArea textArea;
    JButton newButton, openButton, saveButton, clearButton;

    // Constructor
    public TextEditor() {

        // Window settings
        setTitle("Simple Text Editor");
        setSize(700, 500);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Text area
        textArea = new JTextArea();
        textArea.setFont(new Font("Arial", Font.PLAIN, 16));

        JScrollPane scrollPane = new JScrollPane(textArea);
        add(scrollPane, BorderLayout.CENTER);

        // Panel for buttons
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());

        // Buttons
        newButton = new JButton("New");
        openButton = new JButton("Open");
        saveButton = new JButton("Save");
        clearButton = new JButton("Clear");

        panel.add(newButton);
        panel.add(openButton);
        panel.add(saveButton);
        panel.add(clearButton);

        add(panel, BorderLayout.NORTH);

        // Button actions
        newButton.addActionListener(this);
        openButton.addActionListener(this);
        saveButton.addActionListener(this);
        clearButton.addActionListener(this);

        setVisible(true);
    }

    // Backend
    @Override
    public void actionPerformed(ActionEvent e) {

        // New operation
        if (e.getSource() == newButton) {

            textArea.setText("");

            JOptionPane.showMessageDialog(this,
                    "New file created.");
        }

        // Open operation
        if (e.getSource() == openButton) {

            JFileChooser fileChooser = new JFileChooser();

            int result = fileChooser.showOpenDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {

                File file = fileChooser.getSelectedFile();

                try {
                    BufferedReader reader =
                            new BufferedReader(new FileReader(file));

                    textArea.setText("");

                    String line;

                    while ((line = reader.readLine()) != null) {
                        textArea.append(line + "\n");
                    }

                    reader.close();

                    JOptionPane.showMessageDialog(this,
                            "File opened successfully.");

                } catch (IOException ex) {

                    JOptionPane.showMessageDialog(this,
                            "Error opening file.");
                }
            }
        }

        // Save operation
        if (e.getSource() == saveButton) {

            JFileChooser fileChooser = new JFileChooser();

            int result = fileChooser.showSaveDialog(this);

            if (result == JFileChooser.APPROVE_OPTION) {

                File file = fileChooser.getSelectedFile();

                try {
                    BufferedWriter writer =
                            new BufferedWriter(new FileWriter(file));

                    writer.write(textArea.getText());

                    writer.close();

                    JOptionPane.showMessageDialog(this,
                            "File saved successfully.");

                } catch (IOException ex) {

                    JOptionPane.showMessageDialog(this,
                            "Error saving file.");
                }
            }
        }

        // Clear operation
        if (e.getSource() == clearButton) {

            textArea.setText("");

            JOptionPane.showMessageDialog(this,
                    "Text cleared.");
        }
    }

    // Main method
    public static void main(String[] args) {

        new TextEditor();
    }
}
