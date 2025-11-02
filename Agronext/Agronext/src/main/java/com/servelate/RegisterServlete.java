package com.servelate;

import java.io.IOException;

import com.bean.userBean;
import com.DAO.UserRegisterDAO;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@SuppressWarnings("serial")
@WebServlet("/res")
public class RegisterServlete extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        userBean ub = new userBean();
        ub.setUsername(req.getParameter("uname"));
        ub.setPassword(req.getParameter("pass"));  
        ub.setFname(req.getParameter("fname"));
        ub.setLname(req.getParameter("lname"));
        ub.setMail(req.getParameter("mailid"));
        ub.setAddress(req.getParameter("addr"));
        ub.setPhon(req.getParameter("phon"));

        int k = new UserRegisterDAO().userRegister(ub);
        if (k > 0) {
            req.setAttribute("msg", "User  Registered Successfully");
            RequestDispatcher r = req.getRequestDispatcher("login.jsp");
            r.forward(req, resp);
        } else {
            req.setAttribute("msg", "Registration Failed");
            RequestDispatcher r = req.getRequestDispatcher("register.jsp");
            r.forward(req, resp);
        }
    }
}
