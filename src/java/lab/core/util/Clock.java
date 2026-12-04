package lab.core.util;

import java.time.LocalDateTime;

/** One clock for every part. Tests and demos set -Dlab.now=2026-12-07T07:45 to move time. */
public class Clock {

    public static LocalDateTime now() {
        String demo = System.getProperty("lab.now");
        if (demo != null && !demo.isEmpty()) {
            return LocalDateTime.parse(demo);
        }
        return LocalDateTime.now().withNano(0);
    }
}
