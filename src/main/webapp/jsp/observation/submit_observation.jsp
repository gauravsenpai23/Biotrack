<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../fragments/header.jsp" %>

<h2>Submit a New Observation</h2>
<hr>

<form action="${pageContext.request.contextPath}/submit" method="post" enctype="multipart/form-data">
    <div class="mb-3">
        <label for="image" class="form-label">Upload Image (Max 5MB, JPG/PNG)</label>
        <input type="file" class="form-control" id="image" name="image" accept="image/jpeg, image/png" required>
    </div>
    <div class="mb-3">
        <label for="species" class="form-label">Species (Scientific or Common Name)</label>
        <input type="text" class="form-control" id="species" name="species" placeholder="Start typing to search...">
        <div id="species-suggestions"></div>
        <input type="hidden" id="species_id" name="species_id">
    </div>
    <div class="mb-3">
        <label for="map" class="form-label">Location</label>
        <div id="map" style="height: 400px;"></div>
        <input type="hidden" id="latitude" name="latitude">
        <input type="hidden" id="longitude" name="longitude">
    </div>
    <div class="mb-3">
        <label for="observed_date" class="form-label">Date Observed</label>
        <input type="date" class="form-control" id="observed_date" name="observed_date" required>
    </div>
    <div class="mb-3">
        <label for="description" class="form-label">Description</label>
        <textarea class="form-control" id="description" name="description" rows="3" maxlength="500"></textarea>
    </div>
    <div class="form-check mb-3">
        <input class="form-check-input" type="checkbox" id="needs_id" name="needs_id" value="true">
        <label class="form-check-label" for="needs_id">
            Needs Identification?
        </label>
    </div>
    <button type="submit" class="btn btn-primary">Submit Observation</button>
</form>

<%@ include file="../fragments/footer.jsp" %>
