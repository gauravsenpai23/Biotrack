<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="models.User" %>
<%@ page import="java.util.List" %>
<%@ page import="models.Observation" %>
<%@ include file="../fragments/header.jsp" %>

<% User profileUser = (User) request.getAttribute("profileUser");
    User sessionUser = (User) session.getAttribute("user");
    List<Observation> observations = (List<Observation>) request.getAttribute("observations");
    List<User> following = (List<User>) request.getAttribute("following");
    List<User> followers = (List<User>) request.getAttribute("followers");
    boolean isFollowing = (Boolean) request.getAttribute("isFollowing");
    String profileImg = profileUser.getProfileImg() == null || profileUser.getProfileImg().isEmpty()
            ? "default.png"
            : profileUser.getProfileImg();
%>
<style>

    .nav-tabs .nav-link {
        color: black !important;
        border-color: black !important;
    }

    .nav-tabs .nav-link.active {
        color: white !important;
        background-color: black !important;
        border-color: black !important;
    }
</style>

<div class="row">
    <div class="col-md-4">
        <img src="${pageContext.request.contextPath}/uploads/profiles/<%= profileImg %>" class="img-fluid rounded-circle mb-3" alt="Profile Image">
        <h2><%= profileUser.getUsername() %></h2>
        <p><%= profileUser.getBio() != null ? profileUser.getBio() : "" %></p>

        <% if (sessionUser != null && sessionUser.getUserId() == profileUser.getUserId()) { %>
        <button class="btn btn-primary" data-bs-toggle="modal" data-bs-target="#editProfileModal">Edit Profile</button>
        <% } else if (sessionUser != null) { %>
        <button class="btn <%= isFollowing ? "btn-secondary" : "btn-success" %>" id="follow-btn" data-user-id="<%= profileUser.getUserId() %>">
            <%= isFollowing ? "Unfollow" : "Follow" %>
        </button>
        <% } %>
    </div>
    <div class="col-md-8">
        <ul class="nav nav-tabs" id="profileTabs" role="tablist">
            <li class="nav-item" role="presentation">
                <button class="nav-link active" id="observations-tab" data-bs-toggle="tab" data-bs-target="#observations" type="button" role="tab" aria-controls="observations" aria-selected="true">Observations (<%= observations.size() %>)</button>
            </li>
            <li class="nav-item" role="presentation">
                <button class="nav-link" id="following-tab" data-bs-toggle="tab" data-bs-target="#following" type="button" role="tab" aria-controls="following" aria-selected="false">Following (<%= following.size() %>)</button>
            </li>
            <li class="nav-item" role="presentation">
                <button class="nav-link" id="followers-tab" data-bs-toggle="tab" data-bs-target="#followers" type="button" role="tab" aria-controls="followers" aria-selected="false">Followers (<%= followers.size() %>)</button>
            </li>
        </ul>
        <div class="tab-content" id="profileTabsContent">
            <div class="tab-pane fade show active" id="observations" role="tabpanel" aria-labelledby="observations-tab">
                <% if (observations != null && !observations.isEmpty()) {
                    for (Observation obs : observations) { %>
                <div class="card mt-3">
                    <div class="card-body">
                        <p class="card-text"><%= obs.getDescription() %></p>
                        <img src="${pageContext.request.contextPath}/<%= obs.getImagePath() %>" class="img-fluid" alt="Observation Image">
                    </div>
                </div>
                <%  }
                } else { %>
                <p class="mt-3">No observations yet.</p>
                <% } %>
            </div>
            <div class="tab-pane fade" id="following" role="tabpanel" aria-labelledby="following-tab">
                <ul class="list-group mt-3">
                    <% for (User followedUser : following) { %>
                    <li class="list-group-item"><a href="${pageContext.request.contextPath}/profile?user_id=<%= followedUser.getUserId() %>"><%= followedUser.getUsername() %></a></li>
                    <% } %>
                </ul>
            </div>
            <div class="tab-pane fade" id="followers" role="tabpanel" aria-labelledby="followers-tab">
                <ul class="list-group mt-3">
                    <% for (User followerUser : followers) { %>
                    <li class="list-group-item"><a href="${pageContext.request.contextPath}/profile?user_id=<%= followerUser.getUserId() %>"><%= followerUser.getUsername() %></a></li>
                    <% } %>
                </ul>
            </div>
        </div>
    </div>
</div>

<!-- Edit Profile Modal -->
<div class="modal fade" id="editProfileModal" tabindex="-1" aria-labelledby="editProfileModalLabel" aria-hidden="true">
    <div class="modal-dialog">
        <div class="modal-content">
            <div class="modal-header">
                <h5 class="modal-title" id="editProfileModalLabel">Edit Profile</h5>
                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
            </div>
            <div class="modal-body">
                <form action="${pageContext.request.contextPath}/updateProfile" method="post" enctype="multipart/form-data">
                    <div class="mb-3">
                        <label for="profileImage" class="form-label">Profile Image</label>
                        <input type="file" class="form-control" id="profileImage" name="profileImage">
                    </div>
                    <div class="mb-3">
                        <label for="bio" class="form-label">Bio</label>
                        <textarea class="form-control" id="bio" name="bio" rows="3"><%= profileUser.getBio() != null ? profileUser.getBio() : "" %></textarea>
                    </div>
                    <button type="submit" class="btn btn-primary">Save changes</button>
                </form>
            </div>
        </div>
    </div>
</div>

<%@ include file="../fragments/footer.jsp" %>