package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigReader {
    private static final Properties props = new Properties();

    static {
        try (InputStream in = ConfigReader.class.getClassLoader()
                .getResourceAsStream("config.properties")) {
            if (in == null) {
                throw new IllegalStateException("config.properties bulunamadı");
            }
            props.load(in);
        } catch (IOException e) {
            throw new IllegalStateException("config.properties okunamadı", e);
        }
    }

    // Komut satırından verilen -Dkey=value, dosyadaki değerin önüne geçer
    public static String get(String key) {
        String fromCommandLine = System.getProperty(key);
        return fromCommandLine != null ? fromCommandLine : props.getProperty(key);
    }



}
