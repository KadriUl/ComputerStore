import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL =
        "jdbc:sqlserver://localhost:1433;"
        + "databaseName=ComputerStore;"
        + "encrypt=true;"
        + "trustServerCertificate=true;";

    private static final String USER = "computerstore_user";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(
            URL, USER, System.getenv("COMPUTERSTORE_PASSWORD")
        );
    }
}
