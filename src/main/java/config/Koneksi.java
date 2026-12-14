package config;
import java.sql.*;
public class Koneksi {
 public static Connection buka() throws SQLException { return DriverManager.getConnection(System.getProperty("db.url","jdbc:mysql://localhost:3306/investasi_barang"),System.getProperty("db.user","root"),System.getProperty("db.password","")); }
}
