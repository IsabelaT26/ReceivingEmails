package org.example;

import jakarta.mail.*;

import java.io.IOException;
import java.util.Properties;

public class EmailReader {

    public static void readMessages(String server, int port, String username, String password) {
        Store store = null;
        Folder folder = null;

        try {
            store = getImapStore(server, port, username, password);
            folder = getFolderFromStore(store, "INBOX");

            int numberOfmessages = folder.getMessageCount();

            Message[] messages = folder.getMessages(Math.max(1, numberOfmessages - 19), numberOfmessages);

        } catch (Exception e) {
            System.out.println("Something Went wrong");
            e.printStackTrace();
        } finally {
            closeFolder(folder);
            closeStore(store);
        }
    }

    private static Store getImapStore(String server, int port, String username, String password) throws MessagingException {
        Session session = Session.getInstance(getImapProperties());
        Store store = session.getStore("imaps");
        store.connect(server, port, username, password);
        return store;
    }

    private static Properties getImapProperties() {
        Properties props = new Properties();
        props.put("mail.imaps.host", "imap.gmail.com");
        props.put("mail.imaps.ssl.trust", "imap.gmail.com");
        props.put("mail.imaps.port", "993");
        props.put("mail.imaps.starttls.enable", "true");
        props.put("mail.imaps.connectiontimeout", "10000");
        props.put("mail.imaps.timeout", "10000");
        return props;
    }

    private static Folder getFolderFromStore(Store store, String folderName) throws MessagingException {
        Folder folder = store.getFolder(folderName);
        folder.open(Folder.READ_ONLY);
        return folder;
    }

    private static void closeFolder(Folder folder) {
        if (folder != null && folder.isOpen()) {
            try {
                folder.close(true);
            } catch (MessagingException e) {
                e.printStackTrace();
            }
        }
    }

    private static void closeStore(Store store) {
        if (store != null && store.isConnected()) {
            try {
                store.close();
            } catch (MessagingException e) {
                e.printStackTrace();
            }
        }
    }
}