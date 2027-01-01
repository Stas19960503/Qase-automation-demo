package helpers;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class TestDataLoader {
    private static final Properties props = new Properties();

    static {
        try (InputStream input = TestDataLoader.class.getClassLoader().getResourceAsStream("userdata.properties")) {
            if (input == null) {
                throw new RuntimeException("Не удалось найти файл");
            }
            props.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка при чтении файла", e);
        }
    }

    public static String get(String key) {
        return props.getProperty(key);
    }
}
