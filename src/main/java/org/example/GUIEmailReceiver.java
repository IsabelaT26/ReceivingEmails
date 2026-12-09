package org.example;
import javax.swing.*;
import java.awt.*;

//This GUI was created with the help of AI since i am not very familiar with swing.

public class GUIEmailReceiver{

    public static void main(String[] args){

        JFrame frame = new JFrame("Epost");
        JPanel panel = new JPanel(new BorderLayout(0, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));

        JPanel fieldsPanel = new JPanel(new GridLayout(4, 2, 8, 8));

        JTextArea unreadEmailsArea = new JTextArea(10, 40);
        unreadEmailsArea.setEditable(false);
        unreadEmailsArea.setLineWrap(true);
        unreadEmailsArea.setWrapStyleWord(true);

        JScrollPane unreadEmailsScrollPane = new JScrollPane(unreadEmailsArea);

        JTextArea readingEmailArea  = new JTextArea(10, 40);
        readingEmailArea.setEditable(false);
        readingEmailArea.setLineWrap(true);
        readingEmailArea.setWrapStyleWord(true);

        JScrollPane readingEmailScrollPane = new JScrollPane(readingEmailArea);


        JLabel server = new JLabel("Server");
        JLabel port = new JLabel("Port");
        JLabel username = new JLabel("Username");
        JLabel password = new JLabel("Password");

        JTextField serverField = new JTextField("imap.gmail.com");

        JTextField portField = new JTextField("993");

        JTextField usernameField = new JTextField();
        JPasswordField passwordField = new JPasswordField();


        fieldsPanel.add(server);
        fieldsPanel.add(serverField);
        fieldsPanel.add(port);
        fieldsPanel.add(portField);
        fieldsPanel.add(username);
        fieldsPanel.add(usernameField);
        fieldsPanel.add(password);
        fieldsPanel.add(passwordField);
        panel.add(fieldsPanel, BorderLayout.NORTH);
        panel.add(unreadEmailsScrollPane, BorderLayout.CENTER);
        unreadEmailsArea.setText("The list of unread emails will appear here.");
        panel.add(readingEmailScrollPane, BorderLayout.SOUTH);
        readingEmailArea.setText("Click on an email and it will show up here.");

        JButton fetchButton = new JButton("Fetch unread emails");
        panel.add(fetchButton, BorderLayout.EAST);

        fetchButton.addActionListener(event -> {
            unreadEmailsArea.setText("Fetching unread emails...");
            // Call your email receiver here.
            String serverString = serverField.getText().strip();

            if (serverString.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Enter an SMTP server.");
                return;
            }

            int portNumber;
            try {
                portNumber = Integer.parseInt(portField.getText().strip());
                if (portNumber < 1 || portNumber > 65535) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(frame, "Enter a port number from 1 to 65535.");
                return;
            }

            EmailReader.readMessages(serverString, portNumber, usernameField.getText(), new String(passwordField.getPassword()));

            System.out.println("Connection estblished");
        });

        frame.getRootPane().setDefaultButton(fetchButton);


        frame.setSize(600,500);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(panel);
        frame.setVisible(true);
    }

}

