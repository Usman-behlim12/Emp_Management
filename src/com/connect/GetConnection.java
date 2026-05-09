package com.connect;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class GetConnection {
 public static Connection getConnection() {
	// TODO Auto-generated method stub

	 
	 try {
		Class.forName("com.mysql.cj.jdbc.Driver");
	 } catch (ClassNotFoundException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	 }
	 Connection connection=null;
	 try {
		 connection=DriverManager.getConnection("jdbc:mysql://localhost:3307/jdbcpract","root","");
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	 return connection;
	 
	 
}
}
