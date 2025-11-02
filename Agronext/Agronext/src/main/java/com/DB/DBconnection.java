package com.DB;

import java.sql.*;
import static com.DB.DBinfo.*;
public class DBconnection {
	private static Connection con = null;
	static {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}
	public static Connection getConnection() {
		return con;
	}
}
