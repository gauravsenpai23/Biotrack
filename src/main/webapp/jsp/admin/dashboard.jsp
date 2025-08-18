<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../fragments/header.jsp" %>

<h2>Admin Dashboard</h2>
<hr>

<div class="list-group">
    <a href="${pageContext.request.contextPath}/admin/species" class="list-group-item list-group-item-action">
        Manage Species Suggestions
    </a>
    <a href="#" class="list-group-item list-group-item-action">Manage Users</a>
    <a href="#" class="list-group-item list-group-item-action">View Reports</a>
</div>

<%@ include file="../fragments/footer.jsp" %>
