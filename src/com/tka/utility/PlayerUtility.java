package com.tka.utility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class PlayerUtility {
	static Connection cn = null;
	
	public static Connection getConnection()
	{
		String path = "com.mysql.cj.jdbc.Driver";
		String url = "jdbc:mysql://localhost:3306/batch1271";
		String uname = "root";
		String pass = "root";
		
		try {
			Class.forName(path);
			
			cn = DriverManager.getConnection(url, uname, pass);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return cn;
	}

}
