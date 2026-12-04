package lab.core.controller;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.TreeSet;
import javax.servlet.ServletContext;

/** Builds the menu from WEB-INF/modules/*.properties so a new part appears without changing any code. */
public class Menu {

    public static class Item {
        private final String code, title, action;
        Item(String code, String title, String action) { this.code = code; this.title = title; this.action = action; }
        public String getCode() { return code; }
        public String getTitle() { return title; }
        public String getAction() { return action; }
    }

    public static List<Item> forRole(ServletContext ctx, String role) {
        List<Item> items = new ArrayList<>();
        Set<String> files = ctx.getResourcePaths("/WEB-INF/modules/");
        if (files == null) {
            return items;
        }
        for (String f : new TreeSet<>(files)) {
            if (!f.endsWith(".properties")) {
                continue;
            }
            Properties p = new Properties();
            try (InputStream in = ctx.getResourceAsStream(f)) {
                p.load(new java.io.InputStreamReader(in, "UTF-8"));
            } catch (Exception e) {
                continue; // one broken file must not break the menu of everyone else
            }
            String roles = "," + p.getProperty("roles", "").replace(" ", "") + ",";
            if (roles.contains("," + role + ",") || roles.contains(",All,")) {
                items.add(new Item(p.getProperty("code"), p.getProperty("title"), p.getProperty("home")));
            }
        }
        return items;
    }
}
