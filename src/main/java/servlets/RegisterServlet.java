package servlets;

import dao.UserDAO;
import jakarta.servlet.annotation.WebServlet;
import models.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDAO userDAO = new UserDAO();
        User existingUser = userDAO.getUserByEmail(email);

        if (existingUser != null) {
            response.sendRedirect("jsp/auth/register.jsp?error=true");
        } else {
            User newUser = new User();
            newUser.setUsername(username);
            newUser.setEmail(email);
            newUser.setPasswordHash(password);
            userDAO.createUser(newUser);
            response.sendRedirect("jsp/auth/login.jsp?success=true");
        }
    }
}
