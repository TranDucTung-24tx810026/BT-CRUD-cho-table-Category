package vn.iotstar.configs;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Properties;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


public class DBConnect {

    private static final Logger logger = LoggerFactory.getLogger(DBConnect.class);

    private Properties loadProperties() throws IOException {
        Properties props = new Properties();
        try (InputStream input = getClass().getClassLoader().getResourceAsStream("db.properties")) {
            if (input == null) {
                throw new IOException("Không tìm thấy tệp db.properties");
            }
            props.load(input);
        }
        return props;
    }

    public Connection getConnection() throws Exception {
        try {
            Properties props = loadProperties();
            String serverName = props.getProperty("db.serverName");
            String dbName = props.getProperty("db.dbName");
            String portNumber = props.getProperty("db.portNumber");
            String instance = props.getProperty("db.instance", "");
            String userID = props.getProperty("db.userID");
            String password = props.getProperty("db.password");

            String url = "jdbc:sqlserver://" + serverName + ":" + portNumber;
            if (instance != null && !instance.trim().isEmpty()) {
                url += "\\" + instance;
            }
            url += ";encrypt=true;trustServerCertificate=true;databaseName=" + dbName;

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            logger.info("Đang kết nối tới cơ sở dữ liệu: {}", url);
            return DriverManager.getConnection(url, userID, password);
        } catch (Exception e) {
            logger.error("Lỗi khi kết nối cơ sở dữ liệu với xác thực SQL", e);
            throw e;
        }
    }

    public Connection getConnectionW() throws Exception {
        try {
            Properties props = loadProperties();
            String serverName = props.getProperty("db.serverName");
            String dbName = props.getProperty("db.dbName");
            String portNumber = props.getProperty("db.portNumber");
            String instance = props.getProperty("db.instance", "");

            String url = "jdbc:sqlserver://" + serverName + ":" + portNumber;
            if (instance != null && !instance.trim().isEmpty()) {
                url += "\\" + instance;
            }
            url += ";encrypt=true;trustServerCertificate=true;integratedSecurity=true;databaseName=" + dbName;

            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            logger.info("Đang kết nối tới cơ sở dữ liệu với xác thực Windows: {}", url);
            return DriverManager.getConnection(url);
        } catch (Exception e) {
            logger.error("Lỗi khi kết nối cơ sở dữ liệu với xác thực Windows", e);
            throw e;
        }
    }

    public static void main(String[] args) {
        try (Connection conn = new DBConnect().getConnection();
             PreparedStatement stmt = conn.prepareStatement("INSERT INTO SinhVien(id, name, address) VALUES (?, ?, ?)")) {
            stmt.setInt(1, 3);
            stmt.setString(2, "Duy");
            stmt.setString(3, "HCM");
            stmt.executeUpdate();

            try (PreparedStatement selectStmt = conn.prepareStatement("SELECT * FROM SinhVien");
                 ResultSet rs = selectStmt.executeQuery()) {
                while (rs.next()) {
                    System.out.println(rs.getInt("id") + " " + rs.getString("name") + " " + rs.getString("address"));
                }
            }
        } catch (Exception e) {
            logger.error("Lỗi trong phương thức main", e);
            e.printStackTrace();
        }
    }
}