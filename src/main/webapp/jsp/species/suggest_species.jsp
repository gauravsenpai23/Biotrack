<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ include file="../fragments/header.jsp" %>

<h2>Suggest a New Species</h2>
<hr>
<p>Have you discovered a species not yet in our database? Fill out the form below to suggest it for inclusion.</p>

<form action="${pageContext.request.contextPath}/suggest" method="post" enctype="multipart/form-data">
    <div class="mb-3">
        <label for="scientificName" class="form-label">Suggested Scientific Name</label>
        <input type="text" class="form-control" id="scientificName" name="scientificName" required>
    </div>
    <div class="mb-3">
        <label for="commonName" class="form-label">Suggested Common Name</label>
        <input type="text" class="form-control" id="commonName" name="commonName">
    </div>
    <div class="mb-3">
        <label for="description" class="form-label">Description</label>
        <textarea class="form-control" id="description" name="description" rows="5" maxlength="5000" required></textarea>
    </div>
    <div class="mb-3">
        <label for="image" class="form-label">Upload Reference Image (Max 5MB, JPG/PNG)</label>
        <input type="file" class="form-control" id="image" name="image" accept="image/jpeg, image/png">
    </div>
    <button type="submit" class="btn btn-primary">Submit Suggestion</button>
</form>

<%@ include file="../fragments/footer.jsp" %>
