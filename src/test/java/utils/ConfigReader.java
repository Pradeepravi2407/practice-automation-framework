package utils;

import java.io.FileInputStream; //opens/reads a file from disk
import java.util.Properties; //Java class that reads key=value files

public class ConfigReader {

    // WHY static: one shared copy for whole project, no object creation needed
    private static Properties prop = new Properties();

    // WHY static block: runs automatically once when class is first used
    // HOW: opens config.properties and loads all key=value pairs into memory
    static {
        try {
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);
        } catch (Exception e) {
            e.printStackTrace(); // HOW: if file missing, print error instead of silent fail
        }
    }

    // WHY: other classes ask by key, e.g. get("url"), get("browser")
    // HOW: returns the value written against that key in config.properties
    public static String get(String key) {
        return prop.getProperty(key);
    }
}