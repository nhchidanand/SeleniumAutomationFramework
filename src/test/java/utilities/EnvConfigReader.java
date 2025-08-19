package utilities;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class EnvConfigReader {

    public static String getEnvDetail(String key) {
        Properties props = new Properties();
        InputStream input = null;
            String filePath = "environment/d62/environment.properties";

        try {
            input = new FileInputStream(filePath);  // Use FileInputStream for external file
            props.load(input);
        } catch (IOException e) {
            System.out.println("Error loading properties file: " + e.getMessage());
        } finally {
            try {
                if (input != null) {
                    input.close();
                }
            } catch (IOException e) {
                System.out.println("Error closing file: " + e.getMessage());
            }
        }

        return props.getProperty(key);
    }


        private static Properties prop = new Properties();

        public static void load() {
            try {
                // 1. Load selector file
                Properties selector = new Properties();
                try (InputStream selectorInput = EnvConfigReader.class
                        .getClassLoader()
                        .getResourceAsStream("environment.properties")) {
                    selector.load(selectorInput);
                }

                // 2. Allow system property override (from IntelliJ or Maven)
                String env = System.getProperty("env", selector.getProperty("env"));

                // 3. Load env-specific config file
                String envFile = "env." + env + ".properties";
                try (InputStream envInput = EnvConfigReader.class
                        .getClassLoader()
                        .getResourceAsStream(envFile)) {
                    if (envInput == null) {
                        throw new RuntimeException("Environment file not found: " + envFile);
                    }
                    prop.load(envInput);
                }

            } catch (IOException e) {
                throw new RuntimeException("Failed to load environment config", e);
            }
        }

        public static String get(String key) {
            return prop.getProperty(key);
        }

}
