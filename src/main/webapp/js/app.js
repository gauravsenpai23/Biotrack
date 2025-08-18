$(document).ready(function() {

    $(document).on('click', '.like-btn', function() {
        let likeBtn = $(this);
        let observationId = likeBtn.data('observation-id');

        $.post('like', { observationId: observationId }, function(response) {
            $('#like-count-' + observationId).text(response.likes);
            const icon = likeBtn.find('i');
            if (response.liked) {
                likeBtn.removeClass('btn-outline-danger').addClass('btn-danger');
                icon.removeClass('bi-heart').addClass('bi-heart-fill');
            } else {
                likeBtn.removeClass('btn-danger').addClass('btn-outline-danger');
                icon.removeClass('bi-heart-fill').addClass('bi-heart');
            }
        });
    });

    $('#species').on('keyup', function() {
        let query = $(this).val();
        if (query.length > 2) {
            $.get('searchSpecies', { query: query }, function(data) {
                let suggestions = '';
                data.forEach(function(species) {
                    suggestions += `<div class="suggestion-item" data-id="${species.speciesId}">${species.scientificName} (${species.commonName})</div>`;
                });
                $('#species-suggestions').html(suggestions);
            });
        }
    });

    $(document).on('click', '.suggestion-item', function() {
        $('#species').val($(this).text());
        $('#species_id').val($(this).data('id'));
        $('#species-suggestions').html('');
    });

    const POST_LIMIT = 10;
    let offset = POST_LIMIT;
    let currentFilter = 'recent';
    let currentQuery = '';
    let isLoading = false;

    function loadObservations(replace = false) {
        if (isLoading) return;
        isLoading = true;

        const loadBtn = $('#load-more-btn');
        const feed = $('#observation-feed');

        let params = {
            offset: replace ? 0 : offset,
            filter: currentFilter,
            query: currentQuery
        };

        $.get('feed', params, function(data) {
            if (replace) {
                feed.html(data);
                offset = POST_LIMIT;
            } else {
                feed.append(data);
                offset += POST_LIMIT;
            }

            if (data.trim().length === 0 && !replace) {
                loadBtn.text('No more posts').prop('disabled', true);
            } else {
                loadBtn.text('Load More').prop('disabled', false);
            }
            isLoading = false;
        });
    }

    $('#load-more-btn').on('click', function() {
        loadObservations();
    });

    $('#search-form').on('submit', function(e) {
        e.preventDefault();
        currentQuery = $(this).find('input[name="query"]').val();
        currentFilter = 'recent';
        $('#filter-form select').val('recent');
        loadObservations(true);
    });

    $('#filter-form select').on('change', function() {
        currentFilter = $(this).val();
        loadObservations(true);
    });

    $(document).on('click', '#follow-btn', function() {
        let followBtn = $(this);
        let followeeId = followBtn.data('user-id');
        let action = followBtn.text().trim().toLowerCase();

        $.post('follow', { followeeId: followeeId, action: action }, function(response) {
            if (response.status === 'success') {
                if (response.isFollowing) {
                    followBtn.text('Unfollow').removeClass('btn-success').addClass('btn-secondary');
                } else {
                    followBtn.text('Follow').removeClass('btn-secondary').addClass('btn-success');
                }
            }
        });
    });

    $('#suggest-species-form').on('submit', function(e) {
        e.preventDefault();
        const form = $(this);
        const alert = $('#suggestion-alert');

        $.post('suggestSpecies', form.serialize(), function(response) {
            if (response.status === 'success') {
                alert.fadeIn();
                form.trigger('reset');
                setTimeout(() => {
                    alert.fadeOut();
                    $('#suggestSpeciesModal').modal('hide');
                }, 2000);
            }
        });
    });
});