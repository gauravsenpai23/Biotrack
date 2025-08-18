package servlets;

import dao.ObservationDAO;
import jakarta.servlet.annotation.WebServlet;
import models.Observation;
import models.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;

@WebServlet("/home")
public class HomeServlet extends HttpServlet {
    private static final int POST_LIMIT = 10;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/jsp/auth/login.jsp");
            return;
        }

        String offsetStr = request.getParameter("offset");
        int offset = 0;
        if (offsetStr != null && !offsetStr.isEmpty()) {
            try {
                offset = Integer.parseInt(offsetStr);
            } catch (NumberFormatException e) {
                // Ignore invalid offset
            }
        }

        ObservationDAO observationDAO = new ObservationDAO();
        List<Observation> feedObservations = observationDAO.getRecentObservations(POST_LIMIT, offset);

        request.setAttribute("observations", feedObservations);

        if (offset > 0) {
            request.getRequestDispatcher("jsp/fragments/_observation_feed.jsp").forward(request, response);
        } else {
            request.getRequestDispatcher("jsp/home.jsp").forward(request, response);
        }
    }
}
