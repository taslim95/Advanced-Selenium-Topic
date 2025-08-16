package PropertiesFileDemo;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class ReadConfigFile {

    private Properties properties; // Encapsulated properties object
    private final String path = "C:\\Users\\Hp\\Desktop\\CodeStudio\\Test1\\src\\test\\java\\PropertiesFileDemo\\Config.properties";

    // Constructor to initialize and load the properties file
    public ReadConfigFile() {
        properties = new Properties();
        try (FileInputStream fis = new FileInputStream(path)) {
            properties.load(fis);
        } catch (FileNotFoundException e) {
            throw new RuntimeException("Properties file not found at path: " + path, e);
        } catch (IOException e) {
            throw new RuntimeException("Error loading properties file at path: " + path, e);
        }
    }

    // Method to get URL
    public String getURL() {
        String url = properties.getProperty("url");
        if (url != null) {
            return url;
        } else {
            throw new RuntimeException("URL not specified in properties file.");
        }
    }

    // Method to get username
    public String getUserName() {
        String username = properties.getProperty("username");
        if (username != null) {
            return username;
        } else {
            throw new RuntimeException("Username not specified in properties file.");
        }
    }

    // Method to get password
    public String getPassword() {
        String password = properties.getProperty("password");
        if (password != null) {
            return password;
        } else {
            throw new RuntimeException("Password not specified in properties file.");
        }
    }
}
