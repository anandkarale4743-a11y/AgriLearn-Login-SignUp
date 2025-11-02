package com.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import com.bean.userBean;
import com.DB.DBconnection;

public class UserRegisterDAO {
    public int userRegister(userBean ub) {
        int k = 0;
        Connection con = DBconnection.getConnection();
        PreparedStatement ps = null;
        try {
            // Specify columns explicitly to omit user_id (auto-increment)
            String sql = "INSERT INTO user (uname,fname, lname,password, addr, email, phon) VALUES (?, ?, ?, ?, ?, ?, ?)";
            ps = con.prepareStatement(sql);

            ps.setString(1, ub.getUsername());
            ps.setString(2, ub.getFname());
            ps.setString(3, ub.getLname());
            ps.setString(4, ub.getPassword());
            ps.setString(5, ub.getAddress());
            ps.setString(6, ub.getMail());
            ps.setString(7, ub.getPhon());

            k = ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } 
        return k;
    }
}
