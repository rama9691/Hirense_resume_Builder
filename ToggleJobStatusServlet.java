package hiresenseapp.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import hiresenseapp.dao.jobDao;


public class ToggleJobStatusServlet extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession(false);
		if(session==null||session.getAttribute("userId")==null||!"employe".equals((String)session.getAttribute("userRole"))) {
 			response.sendRedirect("login.jsp");
			return;
			
			
		}
		int jobId=Integer.parseInt(request.getParameter("jobId"));
		try {
			jobDao.toggleJobStatus(jobId);
			response.sendRedirect("EmployeDashboardServlet");
		}
		catch(Exception ex) {
			ex.printStackTrace();
			response.sendRedirect("EmployeDashboardServlet?error=1");
		}

		
	}
}

	