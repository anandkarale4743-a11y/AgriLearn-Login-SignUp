package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.bean.userBean;
import com.DB.DBconnection;

public class UserLohinDAO {
	public userBean ubean = null;

	public userBean login(String uname, String pass) {
		Connection con = DBconnection.getConnection();
		try {
			PreparedStatement ps = con.prepareStatement("select * from user where uname=? and password=?");
			ps.setString(1, uname);
			ps.setString(2, pass);
			ResultSet rs=ps.executeQuery();
			if(rs.next()) {
				ubean =new userBean();
				ubean.setId(rs.getInt("id"));
				ubean.setUsername(rs.getString("uname"));
				ubean.setPassword(rs.getString("password"));
				ubean.setFname(rs.getString("fname"));
				ubean.setLname(rs.getString("lname"));
				ubean.setAddress(rs.getString("addr"));
				ubean.setMail(rs.getString("email"));
				ubean.setPhon(rs.getString("phon"));
			}
		} catch (SQLException e) {

			e.printStackTrace();
		}
		return ubean;

	}

}
