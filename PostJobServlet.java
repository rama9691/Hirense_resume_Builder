package hiresenseapp.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import hiresenseapp.dao.jobDao;
import hiresenseapp.pojo.JobPojo;

 
public class PostJobServlet extends HttpServlet {
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		HttpSession session=request.getSession(false);
		if(session==null||session.getAttribute("userId")==null||!"employe".equals((String)session.getAttribute("userRole"))) {
			response.sendRedirect("login.jsp");
			return;
			
			
		}
		try {
			int employerId=(Integer)session.getAttribute("userId");
			String title=request.getParameter("title");
			String description=request.getParameter("description");
			String skills=request.getParameter("skills");
			String company=request.getParameter("company");
			String location=request.getParameter("location");
			String experince=request.getParameter("experince");
			String PackageLpa=request.getParameter("PackageLpa");
			int vaccancies=Integer.parseInt(request.getParameter("vaccancies"));
			JobPojo job=new JobPojo();
			job.setTitle(title);
			job.setDescription(description);
			job.setSkills(skills);
			job.setCompany(company);
			job.setLocation(location);
			job.setExperience(experince);
			job.setPackageLpa(PackageLpa);
			job.setVacancies(vaccancies);
			job.setEmployerId(employerId);
			boolean result=jobDao.postJob(job);
			if(result) {
				response.sendRedirect("EmployeDashboardServlet?success=1");
				
			}
			else {
				response.sendRedirect("EmployeDashboardServlet?error=1");
			}
			
			
			
		}
		catch(Exception ex) {
			ex.printStackTrace();
			response.sendRedirect("EmployeDashboardServlet?error=1");
		}
		
	}

}
