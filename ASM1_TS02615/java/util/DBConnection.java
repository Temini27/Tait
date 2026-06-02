package util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection { // ĐÃ ĐỔI TÊN lớp thành DBConnection
    
    public Connection getConnection() throws Exception {
        String serverName = "localhost";
        String portNumber = "1433";
        String dbName = "EmployeeDB"; // Thay bằng tên Database của bạn
        String userID = "sa";      // Thay bằng tài khoản SQL Server
        String password = "123";    // Thay bằng mật khẩu SQL Server
        
        String url = "jdbc:sqlserver://" + serverName + ":" + portNumber + ";databaseName=" + dbName + ";encrypt=true;trustServerCertificate=true;";
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(url, userID, password);
    }
}