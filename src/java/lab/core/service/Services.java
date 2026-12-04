package lab.core.service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

/**
 * Finds the implementation of a service interface from WEB-INF/classes/services.properties
 * (source: src/java/services.properties). A part swaps a mock for its real service by changing one line there,
 * through a Pull Request, so nobody edits another part's code.
 */
public class Services {

    private static final Map<Class<?>, Object> CACHE = new HashMap<>();
    private static Properties map;

    @SuppressWarnings("unchecked")
    public static synchronized <T> T get(Class<T> type) {
        try {
            if (map == null) {
                map = new Properties();
                try (InputStream in = Services.class.getClassLoader().getResourceAsStream("services.properties")) {
                    if (in != null) {
                        map.load(in);
                    }
                }
            }
            Object o = CACHE.get(type);
            if (o == null) {
                String impl = map.getProperty(type.getName());
                if (impl == null) {
                    throw new IllegalStateException("No implementation registered for " + type.getName());
                }
                o = Class.forName(impl.trim()).newInstance();
                CACHE.put(type, o);
            }
            return (T) o;
        } catch (Exception e) {
            throw new IllegalStateException("Cannot create service " + type.getName() + ": " + e.getMessage(), e);
        }
    }
}
