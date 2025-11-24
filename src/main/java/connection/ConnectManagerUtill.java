package connection;

import java.sql.*;

public final class ConnectManagerUtill {
    private static final String url="db.url";
    private static final String username="db.username";
    private static final String password="db.password";

    private ConnectManagerUtill() {
    }

    public static  Connection getConnection(){
        try {
            return DriverManager.getConnection(PropertiesUtill.getProperties(url),
                    PropertiesUtill.getProperties(username),
                    PropertiesUtill.getProperties(password));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }





}