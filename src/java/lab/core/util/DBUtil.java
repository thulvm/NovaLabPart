package lab.core.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Owned by the core team. Students do not change this class. */
public class DBUtil {

    private static final String DB_NAME = "NovaLabPlatform";
    private static final String DB_USER_NAME = "sa";
    private static final String DB_PASSWORD = "12345";

    public static Connection getConnection() throws ClassNotFoundException, SQLException {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        String url = "jdbc:sqlserver://localhost:1433;databaseName=" + DB_NAME;
        return DriverManager.getConnection(url, DB_USER_NAME, DB_PASSWORD);
    }
}
