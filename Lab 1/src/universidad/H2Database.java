package universidad;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class H2Database {
    private static final String URL = "jdbc:h2:~/universidaddb"; 
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {try {Class.forName("org.h2.Driver");} catch (ClassNotFoundException e) {throw new SQLException("No se encontró el driver de H2", e);}
        return DriverManager.getConnection(URL, USER, PASSWORD);}
}
