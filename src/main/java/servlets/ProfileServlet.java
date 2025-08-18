package servlets;

import dao.FollowDAO;
import dao.ObservationDAO;
import dao.UserDAO;
import jakarta.servlet.annotation.WebServlet;
import models.Observation;
import models.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String userIdStr = request.getParameter("user_id");
        User sessionUser = (User) request.getSession().getAttribute("user");
        User profileUser;

        UserDAO userDAO = new UserDAO();

        if (userIdStr != null && !userIdStr.isEmpty()) {
            int userId = Integer.parseInt(userIdStr);
            profileUser = userDAO.getUserById(userId);
        } else {
            profileUser = sessionUser;
        }

        if (profileUser == null) {
            response.sendRedirect("jsp/auth/login.jsp");
            return;
        }

        ObservationDAO observationDAO = new ObservationDAO();
        List<Observation> observations = observationDAO.getObservationsForUser(profileUser.getUserId());

        FollowDAO followDAO = new FollowDAO();
        List<User> following = followDAO.getFollowing(profileUser.getUserId());
        List<User> followers = followDAO.getFollowers(profileUser.getUserId());

        boolean isFollowing = false;
        if (sessionUser != null && sessionUser.getUserId() != profileUser.getUserId()) {
            isFollowing = followDAO.isFollowing(sessionUser.getUserId(), profileUser.getUserId());
        }

        request.setAttribute("profileUser", profileUser);
        request.setAttribute("observations", observations);
        request.setAttribute("following", following);
        request.setAttribute("followers", followers);
        request.setAttribute("isFollowing", isFollowing);
        
        request.getRequestDispatcher("jsp/user/profile.jsp").forward(request, response);
    }
}
