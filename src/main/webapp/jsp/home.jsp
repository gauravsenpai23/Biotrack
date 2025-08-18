<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="./fragments/header.jsp" %>

<h2>Home Feed</h2>
<hr>

<div class="row mb-4">
    <div class="col-md-8">
        <form id="search-form">
            <div class="input-group">
                <input type="text" class="form-control" name="query" placeholder="Search by species name...">
                <button class="btn btn-outline-secondary" type="submit">Search</button>
            </div>
        </form>
    </div>
    <div class="col-md-4">
        <form id="filter-form">
            <select class="form-select" name="filter">
                <option value="recent" selected>Sort by: Most Recent</option>
                <option value="likes">Sort by: Most Liked</option>
            </select>
        </form>
    </div>
</div>

<div id="observation-feed">
    <jsp:include page="./fragments/_observation_feed.jsp" />
</div>

<div class="d-grid gap-2 mt-4">
  <button class="btn btn-primary" id="load-more-btn">Load More</button>
</div>

<%@ include file="./fragments/footer.jsp" %>

