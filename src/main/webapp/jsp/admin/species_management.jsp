<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List" %>
<%@ page import="models.SpeciesSuggestion" %>
<%@ include file="../fragments/header.jsp" %>

<h2>Manage Species Suggestions</h2>
<hr>

<table class="table">
    <thead>
        <tr>
            <th scope="col">Scientific Name</th>
            <th scope="col">Common Name</th>
            <th scope="col">Submitted By</th>
            <th scope="col">Actions</th>
        </tr>
    </thead>
    <tbody>
        <% List<SpeciesSuggestion> suggestions = (List<SpeciesSuggestion>) request.getAttribute("suggestions");
           if (suggestions != null && !suggestions.isEmpty()) {
               for (SpeciesSuggestion suggestion : suggestions) { %>
                <tr>
                    <td><%= suggestion.getScientificName() %></td>
                    <td><%= suggestion.getCommonName() %></td>
                    <td><%= suggestion.getUser().getUsername() %></td>
                    <td>
                        <form action="${pageContext.request.contextPath}/admin/approveSpecies" method="post" style="display: inline;">
                            <input type="hidden" name="suggestionId" value="<%= suggestion.getSuggestionId() %>">
                            <input type="hidden" name="action" value="approve">
                            <button type="submit" class="btn btn-success btn-sm">Approve</button>
                        </form>
                        <form action="${pageContext.request.contextPath}/admin/approveSpecies" method="post" style="display: inline;">
                            <input type="hidden" name="suggestionId" value="<%= suggestion.getSuggestionId() %>">
                            <input type="hidden" name="action" value="reject">
                            <button type="submit" class="btn btn-danger btn-sm">Reject</button>
                        </form>
                    </td>
                </tr>
        <%     }
           } else { %>
            <tr>
                <td colspan="4">No pending species suggestions.</td>
            </tr>
        <% } %>
    </tbody>
</table>

<%@ include file="../fragments/footer.jsp" %>
