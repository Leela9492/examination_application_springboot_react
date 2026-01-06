import { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import api from "../api/axios";
import "../css/Exam.css";

function Exam() {
    const navigate = useNavigate();
    const { id } = useParams();

    const [questions, setQuestions] = useState([]);
    const [answers, setAnswers] = useState({});
    const [currentIndex, setCurrentIndex] = useState(0);

    const token = localStorage.getItem("token");

    useEffect(() => {
        api.get(`/exam/${id}`)
            .then((res) => setQuestions(res.data))
            .catch((err) => console.log(err));
    }, [id]);

    const handleChange = (questionId, response) => {
        setAnswers({ ...answers, [questionId]: response });
    };

    const handleSubmit = async () => {
        try {
            const response = await api.post("/auth/userId", { token });
            const userId = response.data;

            const payload = Object.entries(answers).map(
                ([id, response]) => ({
                    id: Number(id),
                    response,
                })
            );

            const result = await api.post(
                `/exam/${id}/submit?userId=${userId}`,
                payload
            );

            navigate("/result", { state: { result: result.data } });
        } catch (err) {
            console.log(err);
        }
    };

    if (questions.length === 0) return <p className="loading">Loading...</p>;

    const currentQuestion = questions[currentIndex];

    const progressPercent =
        (Object.keys(answers).length / questions.length) * 100;

    const isLastQuestionAnswered =
        currentIndex === questions.length - 1 &&
        answers[currentQuestion.id];

    return (
        <div className="exam-container">
            {/* 🔹 Progress Section */}
            <div className="progress-container">
                <span className="progress-text">
                    Question {currentIndex + 1} / {questions.length}
                </span>
                <div className="progress-bar">
                    <div
                        className="progress-fill"
                        style={{ width: `${progressPercent}%` }}
                    />
                </div>
            </div>

            {/* 🔹 Question Card */}
            <div className="question-card">
                <p className="question-text">
                    {currentIndex + 1}. {currentQuestion.question}
                </p>

                {[currentQuestion.option1,
                  currentQuestion.option2,
                  currentQuestion.option3,
                  currentQuestion.option4].map((option, i) => (
                    <label key={i} className="option">
                        <input
                            type="radio"
                            name={currentQuestion.id}
                            checked={answers[currentQuestion.id] === option}
                            onChange={() =>
                                handleChange(currentQuestion.id, option)
                            }
                        />
                        <span>{option}</span>
                    </label>
                ))}
            </div>

            {/* 🔹 Navigation */}
            <div className="navigation">
                <button
                    className="nav-btn"
                    disabled={currentIndex === 0}
                    onClick={() => setCurrentIndex(currentIndex - 1)}
                >
                    Previous
                </button>

                {currentIndex < questions.length - 1 ? (
                    <button
                        className="nav-btn"
                        onClick={() => setCurrentIndex(currentIndex + 1)}
                    >
                        Next
                    </button>
                ) : (
                    <button
                        className={`finish-btn ${
                            isLastQuestionAnswered ? "active" : ""
                        }`}
                        disabled={!isLastQuestionAnswered}
                        onClick={handleSubmit}
                    >
                        Finish
                    </button>
                )}
            </div>
        </div>
    );
}

export default Exam;
