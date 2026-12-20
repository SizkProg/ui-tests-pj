package utils;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public class Config {
    private static final Properties properties = new Properties();

    static {
        try (InputStream file = Config.class.getResourceAsStream("/config.properties")) {
            if (file == null) {
                throw new IllegalStateException("Нет файла config.properties");
            }
            properties.load(file);
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось прочитать config.properties", e);
        }
    }

    public static String get(String key) {
        return System.getProperty(key, properties.getProperty(key));
    }

    public static Duration timeout() {
        return Duration.ofSeconds(Long.parseLong(get("timeout")));
    }
}
