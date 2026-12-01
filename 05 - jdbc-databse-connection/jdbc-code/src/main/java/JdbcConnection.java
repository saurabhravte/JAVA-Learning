import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcConnection {
    static void main() {
        String DB_URL = "jdbc:postgresql://ep-patient-cherry-bibafbz5-pooler.c-5.ap-southeast-1.aws.neon.tech/neondb?sslmode=require&channelBinding=require";
        String DB_USERNAME = "neondb_owner";
        String DB_PASSWORD = "npg_6QtfAXJKEq8M";

        try (Connection connection = DriverManager.getConnection(DB_URL,DB_USERNAME, DB_PASSWORD)){
            System.out.println("Connected: " + !connection.isClosed());
            System.out.println("Database: " + connection.getMetaData().getDatabaseProductName());
            System.out.println("Driver: " + connection.getMetaData().getDriverName());
        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}
