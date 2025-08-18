package servlets;

import dao.ObservationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Observation;

import java.io.IOException;
import java.util.List;

@WebServlet("/feed")
public class FeedServlet extends HttpServlet {
    private static final int POST_LIMIT = 10;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String filter = request.getParameter("filter");
        String query = request.getParameter("query");
        String offsetStr = request.getParameter("offset");
        int offset = 0;
        if (offsetStr != null && !offsetStr.isEmpty()) {
            offset = Integer.parseInt(offsetStr);
        }

        ObservationDAO observationDAO = new ObservationDAO();
        List<Observation> observations;

        if (query != null && !query.isEmpty()) {
            observations = observationDAO.searchObservationsBySpecies(query, POST_LIMIT, offset);
        } else if ("likes".equals(filter)) {
            observations = observationDAO.getObservationsFilteredByLikes(POST_LIMIT, offset);
        } else {
            observations = observationDAO.getRecentObservations(POST_LIMIT, offset);
        }

        request.setAttribute("observations", observations);
        request.getRequestDispatcher("jsp/fragments/_observation_feed.jsp").forward(request, response);
    }
}
