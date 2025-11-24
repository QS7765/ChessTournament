package connection;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class PropertiesUtill {
    private static Properties properties = new Properties();

    static {
        loadProperty();

    }

    public static String getProperties(String key) {
        return properties.getProperty(key);
    }

    private static void loadProperty() {
        try (InputStream resourceAsStream = PropertiesUtill.class.getClassLoader().
                getResourceAsStream("application.properties"))

        { properties.load(resourceAsStream);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


}