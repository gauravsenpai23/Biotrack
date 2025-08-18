<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../fragments/header.jsp" %>

<div class="row justify-content-center">
    <div class="col-md-6">
        <h2>Login</h2>
        <hr>
        <% if (request.getParameter("error") != null) { %>
            <div class="alert alert-danger">Invalid email or password.</div>
        <% } %>
        <% if (request.getParameter("success") != null) { %>
            <div class="alert alert-success">Registration successful! Please login.</div>
        <% } %>
        <form action="${pageContext.request.contextPath}/login" method="post">
            <div class="mb-3">
                <label for="email" class="form-label">Email address</label>
                <input type="email" class="form-control" id="email" name="email" required>
            </div>
            <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input type="password" class="form-control" id="password" name="password" required>
            </div>
            <button type="submit" class="btn btn-primary">Login</button>
        </form>
        <div class="mt-3">
            <p>Don't have an account? <a href="register.jsp">Register here</a>.</p>
        </div>
    </div>
</div>

<%@ include file="../fragments/footer.jsp" %>
