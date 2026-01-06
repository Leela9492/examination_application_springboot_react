import { useEffect, useState } from "react";
import api from "../api/axios";
import "../css/ExamDashboard.css";
import { useNavigate } from "react-router-dom";

function ExamDashboard() {
    const [exams, setExams] = useState([]);
    const navigate = useNavigate();

    useEffect(() => {
        api.get("/exam/getAllExams")
            .then((res) => setExams(res.data))
            .catch((err) => console.log(err));
    }, []);

    const handleStart = (examId) => {
        navigate(`/exam/${examId}`);
    };

    return (
        <div className="exam-dashboard">
            {exams.map((exam) => (
                <div className="exam-row" key={exam.id}>
                    
                    {/* Subject Image */}
                    <div className="exam-image">
                        <img
                            src={require(`../assets/${exam.category.toLowerCase()}.png`)}
                            alt={exam.category}
                        />
                    </div>

                    {/* Exam Info */}
                    <div className="exam-info">
                        <span className="exam-id">{exam.id}</span>
                        <span className="exam-subject">{exam.category}</span>
                        <span className="exam-level">{exam.difficulty}</span>
                        <span className="exam-questions">
                            {exam.totalQuestions}
                        </span>
                    </div>

                    {/* Start Button */}
                    <div className="exam-action">
                        <button
                            className="start-btn"
                            onClick={() => handleStart(exam.id)}
                        >
                            Start
                        </button>
                    </div>
                </div>
            ))}
        </div>
    );
}

export default ExamDashboard;
