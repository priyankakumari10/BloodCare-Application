package in.bloodsync.dbutil;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
	
	private static Connection conn;
	
	public static void openConnection(String url, String username, String password) {
	
	try {
		conn = DriverManager.getConnection(url,username,password);
		System.out.println("connection open Successfully");
	}catch(SQLException ex) {
		ex.printStackTrace();
	}
	}
    public static Connection getConnection() throws SQLException {
    	if(conn != null) {
    	return conn;
    }
    	throw new SQLException("Connection is null");
}  
    public static void closeConnection() {
    	if(conn != null) {
    		try {
    			conn.close();
    			System.out.println("Connection Closed successfully");
    		}catch(SQLException ex) {
    			ex.printStackTrace();
    		}
    			
    		}
    	}
    }
