import { useParams } from "react-router-dom";
import { useEffect, useState } from "react";
import API from "../api";
import "./reviews.css";

export default function MovieDetails() {
  const { movieId } = useParams();
  const [reviews, setReviews] = useState([]);
  const [rating, setRating] = useState(5);
  const [text, setText] = useState("");

  const userId = localStorage.getItem("userId");

  useEffect(() => {
    API.get(`/reviews/movie/${movieId}`).then(res => setReviews(res.data));
  }, [movieId]);

  const submitReview = async () => {
    await API.post("/reviews", {
      movieId,
      movieTitle: movieId,
      rating,
      reviewText: text,
    });
    window.location.reload();
  };

  return (
    <div style={{ padding: "2rem" }}>
      <h2>Reviews</h2>

      {reviews.map(r => (
        <div className="review-box" key={r.id}>
          <span>⭐ {r.rating}</span>
          <p>{r.reviewText}</p>
        </div>
      ))}

      {userId && (
        <div className="add-review">
          <h3>Add Review</h3>
          <input
            type="number"
            min="1"
            max="10"
            value={rating}
            onChange={e => setRating(e.target.value)}
          />
          <textarea onChange={e => setText(e.target.value)} />
          <button onClick={submitReview}>Submit</button>
        </div>
      )}
    </div>
  );
}
