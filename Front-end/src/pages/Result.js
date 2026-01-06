import { useLocation, useNavigate } from "react-router-dom";
import "../css/Result.css";

function Result() {
  const location = useLocation();
  const navigate = useNavigate();

  if (!location.state || !location.state.result) {
    return (
      <div className="result-container">
        <h2>No result data found</h2>
        <button onClick={() => navigate("/")}>Go Home</button>
      </div>
    );
  }

  const { result } = location.state;

  const totalQuestions = result.totalQuestions;
  const correct = result.score;
  const attempted = result.attempted ?? correct + (result.wrong ?? 0);
  const wrong = result.wrong ?? totalQuestions - correct;

  const percentage = Math.round((correct / totalQuestions) * 100);

  const getColor = () => {
    if (percentage < 40) return "red";
    if (percentage < 60) return "orange";
    if (percentage < 80) return "blue";
    return "green";
  };

  return (
    <div className="result-page">
      {/* Score Card */}
      <div className={`score-card ${getColor()}`}>
        <h3>Your Result</h3>

        <div className="circle">
          <span>{percentage}%</span>
        </div>

        <h2>{percentage >= 80 ? "Excellent" : percentage >= 60 ? "Great" : "Keep Trying"}</h2>
        <p>
          You scored {correct} out of {totalQuestions}
        </p>
      </div>

      {/* Summary Card */}
      <div className="summary-card">
        <h3>Summary</h3>

        <div className="summary-row">
          <span>Total Questions</span>
          <span>{totalQuestions}</span>
        </div>

        <div className="summary-row">
          <span>Attempted</span>
          <span>{attempted}</span>
        </div>

        <div className="summary-row correct">
          <span>Correct</span>
          <span>{correct}</span>
        </div>

        <div className="summary-row wrong">
          <span>Wrong</span>
          <span>{wrong}</span>
        </div>

        <div className="summary-row">
          <span>Score</span>
          <span>
            {correct} / {totalQuestions}
          </span>
        </div>

        {percentage > 40 && (
          <button
            className="certificate-btn"
            onClick={() => navigate("/certificate", { state: { result } })}
          >
            View Certificate
          </button>
        )}

        <button className="home-btn" onClick={() => navigate("/")}>
          Back to Home
        </button>
      </div>
    </div>
  );
}

export default Result;
