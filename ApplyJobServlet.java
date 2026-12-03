package hiresenseapp.controller;

import java.io.IOException;
import java.util.List;


import hiresenseapp.dao.ApplicationDao;
import hiresenseapp.dao.ResumeAnalysisLogDAO;
import hiresenseapp.dao.Userdao;
import hiresenseapp.dao.jobDao;
import hiresenseapp.pojo.ApplicationPojo;
import hiresenseapp.pojo.JobPojo;
import hiresenseapp.pojo.ResumeAnalysisLogsPojo;
import hiresenseapp.pojo.UserPojo;
import hiresenseapp.utils.MailUtil;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


public class ApplyJobServlet<JSONObject> extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("userId") == null || !"user".equals(session.getAttribute("userRole"))) {
            res.sendRedirect("login.jsp");
            return;
        }

        int userId = (int) session.getAttribute("userId");
        int jobId = Integer.parseInt(req.getParameter("jobId"));
        double score = Double.parseDouble(req.getParameter("score"));

        try {

            // ✅ Get resume path from latest resume analysis log

            String resumePath = "N/A";
            List<ResumeAnalysisLogsPojo> logs = ResumeAnalysisLogDAO.getLogsByUser(userId);
            if (!logs.isEmpty()) {
                String resultJson = logs.get(0).getResultJson();
                JSONObject obj = new JSONObject(resultJson);
                org.json.JSONObject obj = new org.json.JSONObject(data);
                resumePath = data.optString("resumePath", "N/A");
            }

            ApplicationPojo app = new ApplicationPojo(0, userId, jobId, resumePath, score, "applied", null);
            ApplicationDao.apply(app);
            UserPojo user = Userdao.getUserById(userId);
            JobPojo job = jobDao.getJobById(jobId);
            MailUtil.sendApplicationConfirmation(user.getName(), user.getEmail(), job.getTitle(), job.getCompany());
            UserPojo user2 = Userdao.getUserById(job.getEmployerId());
            MailUtil.sendNewApplicationNotificationToEmployer(user2.getName(), user2.getEmail(),user.getName(),job.getTitle());

            res.sendRedirect("userDashboard?success=applied");
        } catch (Exception e) {
            e.printStackTrace();
            res.sendRedirect("userDashboard?error=apply_failed");
        }
    }
}
