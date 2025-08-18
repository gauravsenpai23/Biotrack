package servlets;

import dao.ObservationDAO;
import dao.SpeciesDAO;
import jakarta.servlet.annotation.WebServlet;
import models.Observation;
import models.Species;
import models.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;

@WebServlet("/submit")
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2,
                 maxFileSize = 1024 * 1024 * 5,
                 maxRequestSize = 1024 * 1024 * 50)
public class SubmitObservationServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.getRequestDispatcher("jsp/observation/submit_observation.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        String speciesIdStr = request.getParameter("species_id");
        Integer speciesId = (speciesIdStr != null && !speciesIdStr.isEmpty()) ? Integer.parseInt(speciesIdStr) : null;
        double latitude = Double.parseDouble(request.getParameter("latitude"));
        double longitude = Double.parseDouble(request.getParameter("longitude"));
        Date observedDate = Date.valueOf(request.getParameter("observed_date"));
        String description = request.getParameter("description");
        boolean needsId = "true".equals(request.getParameter("needs_id"));

        Part filePart = request.getPart("image");
        String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
        String uploadPath = getServletContext().getRealPath("") + File.separator + "uploads" + File.separator + "observations" + File.separator + user.getUserId();
        File uploadDir = new File(uploadPath);
        if (!uploadDir.exists()) {
            uploadDir.mkdirs();
        }
        filePart.write(uploadPath + File.separator + fileName);
        String imagePath = "uploads/observations/" + user.getUserId() + "/" + fileName;

        Observation observation = new Observation();
        observation.setUser(user);
        if (speciesId != null) {
            SpeciesDAO speciesDAO = new SpeciesDAO();
            Species species = speciesDAO.getSpeciesById(speciesId);
            observation.setSpecies(species);
        }
        observation.setLatitude(BigDecimal.valueOf(latitude));
        observation.setLongitude(BigDecimal.valueOf(longitude));
        observation.setObservedDate(observedDate.toLocalDate());
        observation.setDescription(description);
        observation.setImagePath(imagePath);
        observation.setNeedsId(needsId);

        ObservationDAO observationDAO = new ObservationDAO();
        observationDAO.createObservation(observation);

        response.sendRedirect("home");
    }
}
