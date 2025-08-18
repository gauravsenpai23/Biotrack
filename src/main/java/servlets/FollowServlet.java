package servlets;

import com.google.gson.JsonObject;
import dao.FollowDAO;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.User;

import java.io.IOException;

@WebServlet("/follow")
public class FollowServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        User sessionUser = (User) request.getSession().getAttribute("user");
        if (sessionUser == null) {
            response.sendError(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        int followeeId = Integer.parseInt(request.getParameter("followeeId"));
        String action = request.getParameter("action");

        FollowDAO followDAO = new FollowDAO();
        boolean isFollowing;

        if ("follow".equals(action)) {
            followDAO.follow(sessionUser.getUserId(), followeeId);
            isFollowing = true;
        } else {
            followDAO.unfollow(sessionUser.getUserId(), followeeId);
            isFollowing = false;
        }

        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        JsonObject jsonResponse = new JsonObject();
        jsonResponse.addProperty("status", "success");
        jsonResponse.addProperty("isFollowing", isFollowing);
        response.getWriter().write(jsonResponse.toString());
    }
}
