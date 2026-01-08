import { Link } from "react-router-dom";
import "./moviecard.css";

export default function MovieCard({ movie }) {
  return (
    <div className="movie-card">
      <img
        src={movie.posterUrl || "https://via.placeholder.com/300x450"}
        alt={movie.title}
      />

      <div className="movie-info">
        <h3>{movie.title}</h3>
        <p className="director">🎬 {movie.director}</p>
        <p className="genre">{movie.genre}</p>

        <Link to={`/movie/${movie.movieId}`} className="details-btn">
          View Reviews
        </Link>
      </div>
    </div>
  );
}
