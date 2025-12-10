package hn.uth.inventariodetienda.Modelo;
import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseClient {

        private static final String URL = "jdbc:oracle:thin:@tu_host:puerto/servicio";
        private static final String USER = "tu_usuario";
        private static final String PASS = "tu_password";

        public static Connection getConnection() {
            try {
                return DriverManager.getConnection(URL, USER, PASS);
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
}
