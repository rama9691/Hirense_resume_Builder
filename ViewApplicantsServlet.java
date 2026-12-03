package hiresenseapp.controller;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

import hiresenseapp.dao.ApplicationDao;
import hiresenseapp.dao.jobDao;
import hiresenseapp.pojo.ApplicationPojo;
import hiresenseapp.pojo.JobPojo;


public class ViewApplicantsServlet  extends HttpServlet {
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession(false);
		if(session==null||session.getAttribute("userId")==null||!"employe".equals((String)session.getAttribute("userRole"))) {
 			response.sendRedirect("login.jsp");
			return;
			
			
		}
		try {
			int jobId=Integer.parseInt(request.getParameter("jobId"));
			String status=request.getParameter("status")!=null?request.getParameter("status"):"applied";
			JobPojo job=jobDao.getJobById(jobId);
			if(job==null) {
				response.sendRedirect("EmployeDashboardServlet?error=InvalidJob");
				return;
			}
		List<ApplicationPojo>list=ApplicationDao.getApplicationsByJobAndstatus(jobId, status);
			request.setAttribute("job", job);
			request.setAttribute("applicants", list);
			request.setAttribute("status", status);
			RequestDispatcher rd=request.getRequestDispatcher("viewApplicants.jsp");
			rd.forward(request, response);
			
		}
		catch(Exception ex) {
			throw new ServletException("Unable to fetch applicants or job details");
		}
		
	}

}