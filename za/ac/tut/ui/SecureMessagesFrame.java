/**
 *
 * @author Bafana Bhuda
 */
// SecureMessagesFrame.java
package za.ac.tut.ui;

import za.ac.tut.encryption.MessageEncryptor;
import za.ac.tut.message.Message;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.*;

public class SecureMessagesFrame extends JFrame {
    private JTextArea plainTextArea;
    private JTextArea encryptedTextArea;
    private JMenuBar menuBar;
    private JMenu fileMenu;
    private JMenuItem openItem, encryptItem, saveItem, clearItem, exitItem;

    public SecureMessagesFrame() {
        setTitle("Secure Messages");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        createMenu();
        createTextAreas();
        setVisible(true);
    }

    private void createMenu() {
        menuBar = new JMenuBar();
        fileMenu = new JMenu("File");
        openItem = new JMenuItem("Open file...");
        encryptItem = new JMenuItem("Encrypt message...");
        saveItem = new JMenuItem("Save encrypted message...");
        clearItem = new JMenuItem("Clear");
        exitItem = new JMenuItem("Exit");

        openItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                openFile();
            }
        });

        encryptItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                encryptMessage();
            }
        });

        saveItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveEncryptedMessage();
            }
        });

        clearItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                clearTextAreas();
            }
        });

        exitItem.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        fileMenu.add(openItem);
        fileMenu.add(encryptItem);
        fileMenu.add(saveItem);
        fileMenu.addSeparator();
        fileMenu.add(clearItem);
        fileMenu.addSeparator();
        fileMenu.add(exitItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private void createTextAreas() {
        JPanel textPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        textPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        plainTextArea = new JTextArea();
        plainTextArea.setBorder(BorderFactory.createTitledBorder("Plain message"));
        JScrollPane plainScroll = new JScrollPane(plainTextArea);

        encryptedTextArea = new JTextArea();
        encryptedTextArea.setBorder(BorderFactory.createTitledBorder("Encrypted message"));
        encryptedTextArea.setEditable(false);
        JScrollPane encryptedScroll = new JScrollPane(encryptedTextArea);

        textPanel.add(plainScroll);
        textPanel.add(encryptedScroll);
        add(textPanel, BorderLayout.CENTER);

        JLabel titleLabel = new JLabel("Message Encryptor", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        add(titleLabel, BorderLayout.NORTH);
    }

    private void openFile() {
        JFileChooser fileChooser = new JFileChooser();
        int returnValue = fileChooser.showOpenDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try (BufferedReader reader = new BufferedReader(new FileReader(selectedFile))) {
                StringBuilder content = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    content.append(line).append("\n");
                }
                plainTextArea.setText(content.toString());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error reading file: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void encryptMessage() {
        String plainText = plainTextArea.getText();
        if (plainText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No message to encrypt",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Message plainMessage = new Message(plainText);
        Message encryptedMessage = MessageEncryptor.encrypt(plainMessage);
        encryptedTextArea.setText(encryptedMessage.getContent());
    }

    private void saveEncryptedMessage() {
        String encryptedText = encryptedTextArea.getText();
        if (encryptedText.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No encrypted message to save",
                    "Warning", JOptionPane.WARNING_MESSAGE);
            return;
        }

        JFileChooser fileChooser = new JFileChooser();
        int returnValue = fileChooser.showSaveDialog(this);
        if (returnValue == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(selectedFile))) {
                writer.write(encryptedText);
                JOptionPane.showMessageDialog(this, "Message saved successfully!");
            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error saving file: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void clearTextAreas() {
        plainTextArea.setText("");
        encryptedTextArea.setText("");
    }
}