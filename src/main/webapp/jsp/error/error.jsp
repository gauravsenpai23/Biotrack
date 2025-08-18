<%@ page contentType="text/html;charset=UTF-8" language="java" isErrorPage="true" %>
<%@ include file="../fragments/header.jsp" %>

<div class="container text-center">
    <h1 class="display-1">Oops!</h1>
    <%
        String title = "An unexpected error occurred.";
        String message = "We're sorry, but something went wrong. Please try again later.";
        Integer statusCode = (Integer) request.getAttribute("jakarta.servlet.error.status_code");

        if (statusCode != null) {
            if (statusCode == 404) {
                title = "Page Not Found";
                message = "The page you are looking for might have been removed, had its name changed, or is temporarily unavailable.";
            } else if (statusCode == 500) {
                title = "Internal Server Error";
                message = "There was a problem with our server. We are working to fix it.";
            }
        }
    %>
    <h2 class="display-4"><%= title %></h2>
    <p class="lead"><%= message %></p>
    <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Go to Homepage</a>
</div>

<%@ include file="../fragments/footer.jsp" %>
