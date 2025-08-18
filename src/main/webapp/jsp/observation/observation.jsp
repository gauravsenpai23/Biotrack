<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="models.Observation" %>
<%@ page import="models.Comment" %>
<%@ page import="java.util.List" %>
<%@ include file="../fragments/header.jsp" %>

<%
    Observation observation = (Observation) request.getAttribute("observation");
    List<Comment> comments = (List<Comment>) request.getAttribute("comments");
%>

<div class="row">
    <div class="col-md-8">
        <div class="card">
            <img src="${pageContext.request.contextPath}/<%= observation.getImagePath() %>" class="card-img-top" alt="Observation Image">
            <div class="card-body">
                <h5 class="card-title">
                    Observation by <a href="${pageContext.request.contextPath}/profile?user_id=<%= observation.getUser().getUserId() %>"><%= observation.getUser().getUsername() %></a>
                </h5>
                <p class="card-text"><%= observation.getDescription() %></p>
                <p class="card-text"><small class="text-muted">
                    Location: <a href="https://www.openstreetmap.org/?mlat=<%= observation.getLatitude() %>&mlon=<%= observation.getLongitude() %>#map=15/<%= observation.getLatitude() %>/<%= observation.getLongitude() %>" target="_blank">
                        View Map
                    </a>
                </small></p>
                <p class="card-text"><small class="text-muted">Observed on <%= observation.getObservedDate() %></small></p>
            </div>
        </div>
    </div>
    <div class="col-md-4">
        <h4>Comments</h4>
        <hr>
        <div id="comment-section">
            <% if (comments.isEmpty()) { %>
                <p>No comments yet. Be the first to comment!</p>
            <% } else {
                for (Comment comment : comments) { %>
                    <div class="mb-2">
                        <strong><a href="${pageContext.request.contextPath}/profile?user_id=<%= comment.getUser().getUserId() %>"><%= comment.getUser().getUsername() %></a>:</strong>
                        <span><%= comment.getCommentText() %></span>
                    </div>
            <%  }
            } %>
        </div>
        <hr>
        <% if (session.getAttribute("user") != null) { %>
            <form id="comment-form">
                <div class="mb-3">
                    <label for="commentText" class="form-label">Add a comment</label>
                    <textarea class="form-control" id="commentText" name="commentText" rows="2" required></textarea>
                </div>
                <input type="hidden" name="observationId" value="<%= observation.getObservationId() %>">
                <button type="submit" class="btn btn-primary">Submit</button>
            </form>
        <% } else { %>
            <p><a href="${pageContext.request.contextPath}/jsp/auth/login.jsp">Log in</a> to post a comment.</p>
        <% } %>
    </div>
</div>

<script>
document.addEventListener('DOMContentLoaded', function () {
    const commentForm = document.getElementById('comment-form');
    if (commentForm) {
        commentForm.addEventListener('submit', function (e) {
            e.preventDefault();

            const formData = new FormData(commentForm);
            const observationId = formData.get('observationId');
            const commentText = formData.get('commentText');

            fetch('${pageContext.request.contextPath}/comment', {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/x-www-form-urlencoded',
                },
                body: new URLSearchParams({
                    observationId: observationId,
                    commentText: commentText
                })
            })
            .then(response => response.json())
            .then(data => {
                const commentSection = document.getElementById('comment-section');
                const noCommentsP = commentSection.querySelector('p');
                if (noCommentsP) {
                    noCommentsP.remove();
                }

                const newCommentDiv = document.createElement('div');
                newCommentDiv.classList.add('mb-2');

                const userLink = document.createElement('a');
                userLink.href = `${pageContext.request.contextPath}/profile?user_id=${data.user.userId}`;
                userLink.textContent = data.user.username;

                const strongTag = document.createElement('strong');
                strongTag.appendChild(userLink);

                const commentSpan = document.createElement('span');
                commentSpan.textContent = ` ${data.commentText}`;

                newCommentDiv.appendChild(strongTag);
                newCommentDiv.appendChild(document.createTextNode(':'));
                newCommentDiv.appendChild(commentSpan);
                commentSection.appendChild(newCommentDiv);

                commentForm.reset();
            })
            .catch(error => console.error('Error:', error));
        });
    }
});
</script>

<%@ include file="../fragments/footer.jsp" %>
