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

@WebServlet("/new-species")
public class ViewNewSpeciesServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        SpeciesSuggestionDAO suggestionDAO = new SpeciesSuggestionDAO();
        List<SpeciesSuggestion> suggestions = suggestionDAO.getApprovedSuggestions();
        request.setAttribute("suggestions", suggestions);
        request.getRequestDispatcher("jsp/species/view_new_species.jsp").forward(request, response);
    }
}
