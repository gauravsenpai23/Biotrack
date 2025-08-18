<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="models.SpeciesSuggestion" %>
<%@ include file="../fragments/header.jsp" %>

<h2>Newly Added Species</h2>
<hr>
<p>Browse species recently suggested by our community and approved by our administrators.</p>

<div class="row">
    <% List<SpeciesSuggestion> suggestions = (List<SpeciesSuggestion>) request.getAttribute("suggestions");
       if (suggestions != null && !suggestions.isEmpty()) {
           for (SpeciesSuggestion suggestion : suggestions) { %>
            <div class="col-md-4 mb-4">
                <div class="card">
                    <% if (suggestion.getImagePath() != null && !suggestion.getImagePath().isEmpty()) { %>
                        <img src="${pageContext.request.contextPath}/<%= suggestion.getImagePath() %>" class="card-img-top" alt="<%= suggestion.getScientificName() %>">
                    <% } %>
                    <div class="card-body">
                        <h5 class="card-title"><%= suggestion.getScientificName() %></h5>
                        <h6 class="card-subtitle mb-2 text-muted"><%= suggestion.getCommonName() %></h6>
                        <p class="card-text"><%= suggestion.getDescription() %></p>
                        <p class="card-text"><small class="text-muted">Suggested by: <%= suggestion.getUser().getUsername() %></small></p>
                    </div>
                </div>
            </div>
    <%     }
       } else { %>
        <p>No newly approved species to display yet.</p>
    <% } %>
</div>

<%@ include file="../fragments/footer.jsp" %>
