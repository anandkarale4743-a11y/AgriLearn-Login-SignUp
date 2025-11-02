package com.servelate;

import java.io.IOException;

import com.bean.userBean;
import com.DAO.UserLohinDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@SuppressWarnings("serial")
@WebServlet("/log")
public class LoginServlate extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		userBean ub= new UserLohinDAO().login(req.getParameter("uname"), req.getParameter("pass"));
		if(ub == null) {
			req.setAttribute("msg", "Your Password and Username is not Correct");
			req.getRequestDispatcher("login.jsp").forward(req, resp);
		}
		else {	
			HttpSession session = req.getSession();
			session.setAttribute("ubean", ub);
			// If you want to store just the first name as well (equivalent to the cookie)
			session.setAttribute("fname", ub.getFname());
			// Set session timeout if needed (optional)
			// session.setMaxInactiveInterval(30 * 60); // 30 minutes
			req.getRequestDispatcher("index.html").forward(req, resp);
		}
  	}
}
