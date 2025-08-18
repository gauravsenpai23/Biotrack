<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    if (session.getAttribute("user_id") != null) {
        response.sendRedirect("home");
    } else {
        response.sendRedirect("jsp/auth/login.jsp");
    }
%>
