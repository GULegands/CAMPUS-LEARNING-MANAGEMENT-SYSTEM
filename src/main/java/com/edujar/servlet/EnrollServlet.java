package com.edujar.servlet;

import com.edujar.exception.CoursePlatformException;
import com.edujar.model.Enrollment;
import com.edujar.service.EnrollmentService;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

@WebServlet("/enroll")
public class EnrollServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        Integer userId = (session != null) ? (Integer) session.getAttribute("userId") : null;

        if (userId == null) {
            resp.sendRedirect(req.getContextPath() + "/login");
            return;
        }

        try {
            int courseId = Integer.parseInt(req.getParameter("courseId"));
            Future<Enrollment> future = EnrollmentService.getInstance().submitEnrollmentAsync(userId, courseId);
            Enrollment enrollment = future.get();
            session.setAttribute("flashMessage", "Enrolled successfully! Enrollment ID #" + enrollment.getId());
        } catch (NumberFormatException e) {
            session.setAttribute("flashError", "Invalid course selection.");
        } catch (ExecutionException e) {
            String msg = e.getCause() instanceof CoursePlatformException
                    ? e.getCause().getMessage()
                    : "Unable to complete enrollment.";
            session.setAttribute("flashError", msg);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            session.setAttribute("flashError", "Enrollment was interrupted.");
        }

        resp.sendRedirect(req.getContextPath() + "/courses");
    }
}