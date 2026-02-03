import java.sql.*;
public class DatabaseConnection implements DatabaseConnectionInterface {
    private final String url;
    private final String user;
    private final String password;
    private static DatabaseConnection instance;

    DatabaseConnection(String url, String user, String password) {
        this.url = "jdbc:postgresql://localhost:5432/postgres";;
        this.user = "postgres";
        this.password = "130505";
    }

    public static DatabaseConnection getInstance(String url, String user, String password) {
        if(instance == null) {
            instance = new DatabaseConnection(url, user, password);
        }

        return instance;
    }

    @Override
    public Connection connect() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return conn;
    }
}