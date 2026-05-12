const apiUrl = "/api/movies";
const watchlistUrl = "/api/watchlist";

const movieForm = document.getElementById("movieForm");
const movieList = document.getElementById("movieList");
const movieCount = document.getElementById("movieCount");
const movieSectionTitle = document.getElementById("movieSectionTitle");

movieForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const movie = {
        title: document.getElementById("title").value.trim(),
        genre: document.getElementById("genre").value.trim(),
        director: document.getElementById("director").value.trim(),
        releaseYear: Number(document.getElementById("releaseYear").value),
        rating: Number(document.getElementById("rating").value),
        language: document.getElementById("language").value.trim(),
        mood: document.getElementById("mood").value.trim(),
        imageUrl: document.getElementById("imageUrl").value.trim(),
        trailerUrl: document.getElementById("trailerUrl").value.trim(),
        description: document.getElementById("description").value.trim()
    };

    fetch(apiUrl, {
        method: "POST",
        headers: {"Content-Type": "application/json"},
        body: JSON.stringify(movie)
    })
    .then(response => response.json())
    .then(() => {
        alert("Movie added successfully!");
        movieForm.reset();
        loadMovies();
    })
    .catch(() => alert("Movie not added. Backend problem."));
});

function loadMovies() {
    movieSectionTitle.innerHTML = `<i class="fa-solid fa-clapperboard"></i> Movies`;

    fetch(apiUrl)
        .then(response => response.json())
        .then(movies => displayMovies(movies, false))
        .catch(() => {
            movieList.innerHTML = `<p class="no-data">Backend is not running.</p>`;
        });
}

function searchMovie() {
    const title = document.getElementById("searchInput").value.trim();

    if (title === "") {
        alert("Enter movie name.");
        return;
    }

    movieSectionTitle.innerHTML = `<i class="fa-solid fa-search"></i> Search Results`;

    fetch(`${apiUrl}/search?title=${encodeURIComponent(title)}`)
        .then(response => response.json())
        .then(movies => displayMovies(movies, false))
        .catch(() => alert("Search failed."));
}

function recommendMovies() {
    const genre = document.getElementById("genreChoice").value;
    const mood = document.getElementById("moodChoice").value;
    const language = document.getElementById("languageChoice").value;
    const rating = document.getElementById("ratingChoice").value;
    const year = document.getElementById("yearChoice").value;

    const params = new URLSearchParams();

    if (genre) params.append("genre", genre);
    if (mood) params.append("mood", mood);
    if (language) params.append("language", language);
    if (rating) params.append("rating", rating);
    if (year) params.append("year", year);

    if (params.toString() === "") {
        alert("Choose at least one option.");
        return;
    }

    movieSectionTitle.innerHTML = `<i class="fa-solid fa-star"></i> Recommended Movies`;

    fetch(`${apiUrl}/recommend?${params.toString()}`)
        .then(response => response.json())
        .then(movies => displayMovies(movies, false))
        .catch(() => alert("Recommendation failed."));
}

function deleteMovie(id) {
    if (!confirm("Delete this movie?")) return;

    fetch(`${apiUrl}/${id}`, {method: "DELETE"})
        .then(() => {
            alert("Movie deleted.");
            loadMovies();
        })
        .catch(() => alert("Delete failed."));
}

function addToWatchlist(id) {
    fetch(`${watchlistUrl}/${id}`, {method: "POST"})
        .then(response => response.text())
        .then(message => alert(message))
        .catch(() => alert("Could not add to watchlist."));
}

function loadWatchlist() {
    movieSectionTitle.innerHTML = `<i class="fa-solid fa-bookmark"></i> My Watchlist`;

    fetch(watchlistUrl)
        .then(response => response.json())
        .then(movies => displayMovies(movies, true))
        .catch(() => alert("Could not load watchlist."));
}

function removeFromWatchlist(movieId) {
    fetch(`${watchlistUrl}/${movieId}`, {method: "DELETE"})
        .then(response => response.text())
        .then(message => {
            alert(message);
            loadWatchlist();
        })
        .catch(() => alert("Could not remove from watchlist."));
}

function openTrailer(trailerUrl) {
    if (!trailerUrl || trailerUrl.trim() === "") {
        alert("Trailer not available.");
        return;
    }

    document.getElementById("trailerFrame").src = trailerUrl;
    document.getElementById("trailerModal").style.display = "flex";
}

function closeTrailer() {
    document.getElementById("trailerFrame").src = "";
    document.getElementById("trailerModal").style.display = "none";
}

function getRatingClass(rating) {
    if (rating >= 8.5) return "excellent";
    if (rating >= 7.5) return "good";
    if (rating >= 6.5) return "average";
    return "low";
}

function displayMovies(movies, isWatchlist) {
    movieList.innerHTML = "";
    movieCount.textContent = `Total Movies: ${movies.length}`;

    if (movies.length === 0) {
        movieList.innerHTML = `<p class="no-data">No movies found.</p>`;
        return;
    }

    movies.forEach(movie => {
        const card = document.createElement("div");
        card.className = "movie-card";

        const poster = movie.imageUrl && movie.imageUrl.trim() !== ""
            ? movie.imageUrl
            : "https://via.placeholder.com/300x450?text=No+Poster";

        const ratingClass = getRatingClass(movie.rating);

        if (isWatchlist) {
            card.innerHTML = `
                <div class="poster-container">
                    <img src="${poster}" alt="${movie.title}">
                    <div class="rating-badge ${ratingClass}">⭐ ${movie.rating}/10</div>
                    <div class="overlay"><h3>${movie.title}</h3></div>
                </div>

                <div class="movie-info">
                    <span class="badge">${movie.genre}</span>
                    <div class="rating-box ${ratingClass}">
                        <span>Movie Rating</span>
                        <strong>⭐ ${movie.rating}/10</strong>
                    </div>

                    <button class="delete-btn" onclick="removeFromWatchlist(${movie.movieId})">
                        <i class="fa-solid fa-trash"></i> Remove
                    </button>
                </div>
            `;
        } else {
            card.innerHTML = `
                <div class="poster-container">
                    <img src="${poster}" alt="${movie.title}">
                    <div class="rating-badge ${ratingClass}">⭐ ${movie.rating}/10</div>
                    <div class="overlay"><h3>${movie.title}</h3></div>
                </div>

                <div class="movie-info">
                    <span class="badge">${movie.genre}</span>
                    <span class="badge">${movie.language}</span>
                    <span class="badge">${movie.mood}</span>

                    <p><strong>Director:</strong> ${movie.director}</p>
                    <p><strong>Year:</strong> ${movie.releaseYear}</p>

                    <div class="rating-box ${ratingClass}">
                        <span>Movie Rating</span>
                        <strong>⭐ ${movie.rating}/10</strong>
                    </div>

                    <p><strong>Description:</strong> ${movie.description}</p>

                    <div class="card-actions">
                        <button class="trailer-btn" onclick="openTrailer('${movie.trailerUrl}')">
                            <i class="fa-solid fa-play"></i> Trailer
                        </button>

                        <button class="watch-btn" onclick="addToWatchlist(${movie.id})">
                            <i class="fa-solid fa-bookmark"></i> Watchlist
                        </button>
                    </div>

                    <button class="delete-btn" onclick="deleteMovie(${movie.id})">
                        <i class="fa-solid fa-trash"></i> Delete
                    </button>
                </div>
            `;
        }

        movieList.appendChild(card);
    });
}

loadMovies();