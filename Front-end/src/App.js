import './App.css';
import { BrowserRouter ,Routes,Route} from 'react-router-dom';
import Login from './pages/Login';
import Register from './pages/Register';
import ExamDashboard from './pages/ExamDashboard';
import Exam from './pages/Exam';
import Result from './pages/Result';
import Home from './pages/Home';

function App() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<Home/>}/>
        <Route path="/login" element={<Login/>}/>
        <Route path="/register" element={<Register/>}/>
        <Route path="/exam-dashboard" element={<ExamDashboard/>}/>
        <Route path="/exam/:id" element={<Exam/>}/>
        <Route path="/result" element={<Result/>}/>
      </Routes>
    </BrowserRouter>
  );
}

export default App;
