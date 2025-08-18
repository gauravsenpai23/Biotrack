<%@ page import="java.util.List" %>
<%@ page import="models.Observation" %>
<%@ page import="models.User" %>

<%
    List<Observation> observations = (List<Observation>) request.getAttribute("observations");
    User sessionUser = (User) session.getAttribute("user");

    if (observations != null && !observations.isEmpty()) {
        for (Observation obs : observations) {
%>
<div class="card mb-3">
    <div class="card-body">
        <h5 class="card-title"><a href="${pageContext.request.contextPath}/profile?user_id=<%= obs.getUser().getUserId() %>"><%= obs.getUser().getUsername() %></a></h5>
        <p class="card-text"><%= obs.getDescription() %></p>
        <p class="card-text"><small class="text-muted">
            Location: <a href="https://www.openstreetmap.org/?mlat=<%= obs.getLatitude() %>&mlon=<%= obs.getLongitude() %>#map=15/<%= obs.getLatitude() %>/<%= obs.getLongitude() %>" target="_blank">
            View Map
        </a>
        </small></p>
        <img src="${pageContext.request.contextPath}/<%= obs.getImagePath() %>" class="img-fluid" alt="Observation Image">
        <div class="mt-2">
            <%
                boolean userLiked = false;
                if (sessionUser != null && obs.getLikes() != null) {
                    for (var like : obs.getLikes()) {
                        if (like.getUser().getUserId() == sessionUser.getUserId()) {
                            userLiked = true;
                            break;
                        }
                    }
                }
            %>
            <button class="btn btn-sm <%= userLiked ? "btn-danger" : "btn-outline-danger" %> like-btn" data-observation-id="<%= obs.getObservationId() %>">
                <i class="bi <%= userLiked ? "bi-heart-fill" : "bi-heart" %>"></i>
            </button>
            <span id="like-count-<%= obs.getObservationId() %>"><%= obs.getLikes().size() %></span> Likes
            <a href="${pageContext.request.contextPath}/observation?id=<%= obs.getObservationId() %>" class="btn btn-sm btn-outline-primary">View Comments</a>
        </div>
    </div>
</div>
<%
        }
    }
%>
