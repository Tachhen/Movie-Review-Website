import { useEffect, useState } from "react";
import API from "../api";
import MovieCard from "../components/MovieCard";
import "./movies.css";

export default function Movies() {
  const [movies, setMovies] = useState([]);
  const [search, setSearch] = useState("");

  useEffect(() => {
    API.get("/movies").then(res => setMovies(res.data));
  }, []);

  const filtered = movies.filter(m =>
    m.title.toLowerCase().includes(search.toLowerCase())
  );

  return (
    <div className="movies-page">
      <div className="movies-header">
        <h2>All Movies</h2>
        <input
          placeholder="Search movie..."
          onChange={e => setSearch(e.target.value)}
        />
      </div>

      <div className="movies-grid">
        {filtered.map(movie => (
          <MovieCard key={movie.movieId} movie={movie} />
        ))}
      </div>
    </div>
  );
}
