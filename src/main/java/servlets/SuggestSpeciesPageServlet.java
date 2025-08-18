package servlets;

import dao.SpeciesSuggestionDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import models.SpeciesSuggestion;
import models.User;

import java.io.File;
import java.io.IOException;

@WebServlet("/suggest")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2,
                 maxFileSize = 1024 * 1024 * 5,
                 maxRequestSize = 1024 * 1024 * 50)
public class SuggestSpeciesPageServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("jsp/species/suggest_species.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        if (user == null) {
            response.sendRedirect("jsp/auth/login.jsp");
            return;
        }

        String scientificName = request.getParameter("scientificName");
        String commonName = request.getParameter("commonName");
        String description = request.getParameter("description");

        SpeciesSuggestion suggestion = new SpeciesSuggestion(user, scientificName, commonName, description);

        Part filePart = request.getPart("image");
        if (filePart != null && filePart.getSize() > 0) {
            String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
            String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads" + File.separator + "suggestions";
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) {
                uploadDir.mkdirs();
            }
            filePart.write(uploadPath + File.separator + fileName);
            suggestion.setImagePath("uploads/suggestions/" + fileName);
        }

        SpeciesSuggestionDAO suggestionDAO = new SpeciesSuggestionDAO();
        suggestionDAO.createSuggestion(suggestion);

        response.sendRedirect("home");
    }
}
