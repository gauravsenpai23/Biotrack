package servlets;

import dao.SpeciesSuggestionDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.SpeciesSuggestion;

import java.io.IOException;
import java.util.List;

@WebServlet("/admin/*")
public class AdminServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String path = request.getPathInfo();
        if (path == null || path.equals("/")) {
            request.getRequestDispatcher("/jsp/admin/dashboard.jsp").forward(request, response);
        } else if (path.equals("/species")) {
            SpeciesSuggestionDAO suggestionDAO = new SpeciesSuggestionDAO();
            List<SpeciesSuggestion> suggestions = suggestionDAO.getPendingSuggestions();
            request.setAttribute("suggestions", suggestions);
            request.getRequestDispatcher("/jsp/admin/species_management.jsp").forward(request, response);
        } else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND);
        }
    }
}
