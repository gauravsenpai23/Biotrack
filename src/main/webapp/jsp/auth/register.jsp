<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../fragments/header.jsp" %>

<div class="row justify-content-center">
    <div class="col-md-6">
        <h2>Register</h2>
        <hr>
        <% if (request.getParameter("error") != null) { %>
            <div class="alert alert-danger">Email already in use.</div>
        <% } %>
        <form action="${pageContext.request.contextPath}/register" method="post">
            <div class="mb-3">
                <label for="username" class="form-label">Username</label>
                <input type="text" class="form-control" id="username" name="username" required>
            </div>
            <div class="mb-3">
                <label for="email" class="form-label">Email address</label>
                <input type="email" class="form-control" id="email" name="email" required>
            </div>
            <div class="mb-3">
                <label for="password" class="form-label">Password</label>
                <input type="password" class="form-control" id="password" name="password" required>
            </div>
            <button type="submit" class="btn btn-primary">Register</button>
        </form>
        <div class="mt-3">
            <p>Already have an account? <a href="login.jsp">Login here</a>.</p>
        </div>
    </div>
</div>

<%@ include file="../fragments/footer.jsp" %>
