package uilites;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.testng.Assert;

import io.cucumber.java.en.Then;

public class ConfigReader {

	private static Properties properties;

    static {
        try (FileInputStream fis = new FileInputStream("src/test/java/resources/config.properties")) {
            properties = new Properties();
            properties.load(fis);
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load config.properties file.");
        }
    }

    public static String getProperty(String key) {
        return properties.getProperty(key);
    }







}
