package servlets;

import dao.SpeciesDAO;
import dao.SpeciesSuggestionDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Species;
import models.SpeciesSuggestion;
import models.User;

import java.io.IOException;

@WebServlet("/admin/approveSpecies")
public class ApproveSpeciesServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long suggestionId = Long.parseLong(request.getParameter("suggestionId"));
        String action = request.getParameter("action");
        User adminUser = (User) request.getSession().getAttribute("user");

        SpeciesSuggestionDAO suggestionDAO = new SpeciesSuggestionDAO();

        if ("approve".equals(action)) {
            SpeciesSuggestion suggestion = suggestionDAO.getSuggestionById(suggestionId);
            if (suggestion != null) {
                Species newSpecies = new Species(
                    suggestion.getScientificName(),
                    suggestion.getCommonName(),
                    suggestion.getDescription(),
                    adminUser
                );
                newSpecies.setVerified(true);
                newSpecies.setConservationStatus(Species.ConservationStatus.LEAST_CONCERN);

                SpeciesDAO speciesDAO = new SpeciesDAO();
                speciesDAO.createSpecies(newSpecies);

                suggestionDAO.updateSuggestionStatus(suggestionId, "APPROVED");
            }
        } else if ("reject".equals(action)) {
            suggestionDAO.updateSuggestionStatus(suggestionId, "REJECTED");
        }

        response.sendRedirect(request.getContextPath() + "/admin/species");
    }
}
