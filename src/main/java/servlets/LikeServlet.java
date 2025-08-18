package servlets;

import dao.LikeDAO;
import models.User;
import com.google.gson.Gson;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@WebServlet("/like")
public class LikeServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        long observationId = Long.parseLong(request.getParameter("observationId"));
        User user = (User) request.getSession().getAttribute("user");

        LikeDAO likeDAO = new LikeDAO();
        boolean isLiked = likeDAO.isLiked(observationId, user.getUserId());

        if (isLiked) {
            likeDAO.removeLike(observationId, user.getUserId());
        } else {
            likeDAO.addLike(observationId, user.getUserId());
        }

        int likeCount = (int) likeDAO.getLikeCount(observationId);

        response.setContentType("application/json");
        Map<String, Object> res = new HashMap<>();
        res.put("likes", likeCount);
        res.put("liked", !isLiked);
        new Gson().toJson(res, response.getWriter());
    }
}
