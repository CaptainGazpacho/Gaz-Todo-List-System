package com.gaz.todolist;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public class propertiesManager {
    /**
     * Creates a properties file.
     */
    public static void createProperties() {
        Path p = Path.of("app.properties");
        try {
            Writer w = Files.newBufferedWriter(p);
            Properties props = new Properties();
            props.setProperty("APP_NAME", "GAZ-TODO-LIST");
            props.setProperty("ACCOUNT", "");
            props.setProperty("AUTOSAVE", "");
            props.store(w, "Created properties file.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Sets the account property
     * @param account
     * @throws IOException 
     */
    public static void setAccountProperty(String account) throws IOException {
        Properties prop = new Properties();
        try (FileInputStream in = new FileInputStream("app.properties")) {
            prop.load(in);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        prop.setProperty("ACCOUNT", account);
        try (FileOutputStream out = new FileOutputStream("app.properties")) {
            prop.store(out, "Set the account property.");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads the Account Property if it exists.
     * @return String
     */
    public static String loadAccountProperty() {
        String account = "";
        Properties properties = new Properties();
        try(FileInputStream in = new FileInputStream("app.properties")) {
            properties.load(in);
            account = properties.getProperty("ACCOUNT", "");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return account;
    }

    /**
     * Sets the autosave property
     * @param autosave
     * @throws IOException 
     */
    public static void setAutosaveProperty(boolean autosave) throws IOException {
        Properties prop = new Properties();
        try (FileInputStream in = new FileInputStream("app.properties")) {
            prop.load(in);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        prop.setProperty("AUTOSAVE", "" + autosave);
        try (FileOutputStream out = new FileOutputStream("app.properties")) {
            prop.store(out, "Set the autosave property.");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Loads the Autosave Property if it exists.
     * @return boolean
     */
    public static boolean loadAutosaveProperty() {
        boolean autosave = false;
        Properties properties = new Properties();
        try(FileInputStream in = new FileInputStream("app.properties")) {
            properties.load(in);
            autosave = Boolean.parseBoolean(properties.getProperty("AUTOSAVE", "false"));
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return autosave;
    }

    /**
     * Loads the Session Token Property if it exists.
     * @return String
     */
    public static String loadSessionTokenProperty() {
        String sessionToken = "";
        Properties properties = new Properties();
        try(FileInputStream in = new FileInputStream("app.properties")) {
            properties.load(in);
            sessionToken = properties.getProperty("SESSION_TOKEN", "");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return sessionToken;
    }

    /**
     * Sets the session token property
     * @param sessionToken
     * @throws IOException 
     */
    public static void setSessionTokenProperty(String sessionToken) throws IOException {
        Properties prop = new Properties();
        try (FileInputStream in = new FileInputStream("app.properties")) {
            prop.load(in);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
        prop.setProperty("SESSION_TOKEN", sessionToken);
        try (FileOutputStream out = new FileOutputStream("app.properties")) {
            prop.store(out, "Set the session token property.");
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
