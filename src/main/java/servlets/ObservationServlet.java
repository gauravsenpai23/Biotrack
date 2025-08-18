package servlets;

import dao.CommentDAO;
import dao.ObservationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Comment;
import models.Observation;

import java.io.IOException;
import java.util.List;

@WebServlet("/observation")
public class ObservationServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String idStr = request.getParameter("id");
        if (idStr == null || idStr.isEmpty()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Missing observation ID.");
            return;
        }

        try {
            long observationId = Long.parseLong(idStr);

            ObservationDAO observationDAO = new ObservationDAO();
            Observation observation = observationDAO.getObservationById(observationId);

            if (observation == null) {
                response.sendError(HttpServletResponse.SC_NOT_FOUND, "Observation not found.");
                return;
            }

            CommentDAO commentDAO = new CommentDAO();
            List<Comment> comments = commentDAO.getComments(observationId);

            request.setAttribute("observation", observation);
            request.setAttribute("comments", comments);
            request.getRequestDispatcher("/jsp/observation/observation.jsp").forward(request, response);

        } catch (NumberFormatException e) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid observation ID format.");
        }
    }
}
