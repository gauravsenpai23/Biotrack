package servlets;

import com.google.gson.JsonObject;
import dao.CommentDAO;
import dao.ObservationDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Comment;
import models.Observation;
import models.User;

import java.io.IOException;

@WebServlet("/comment")
public class CommentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long observationId = Long.parseLong(request.getParameter("observationId"));
        User user = (User) request.getSession().getAttribute("user");
        String commentText = request.getParameter("commentText");

        ObservationDAO observationDAO = new ObservationDAO();
        Observation observation = observationDAO.getObservationById(observationId);

        Comment comment = new Comment();
        comment.setObservation(observation);
        comment.setUser(user);
        comment.setCommentText(commentText);

        CommentDAO commentDAO = new CommentDAO();
        commentDAO.addComment(comment);

        JsonObject jsonResponse = new JsonObject();
        jsonResponse.addProperty("commentText", comment.getCommentText());
        JsonObject userJson = new JsonObject();
        userJson.addProperty("userId", user.getUserId());
        userJson.addProperty("username", user.getUsername());
        jsonResponse.add("user", userJson);

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        response.getWriter().write(jsonResponse.toString());
    }
}