import { BrowserRouter as Router, Routes, Route } from "react-router-dom";

// import ReadNote from "./Component/ReadNote";
import "./App.css";
import MyHeader from "./Component/MyHeader";
import Card from "./Component/Card";
import AddNote from "./Component/AddNote";
import UpdateNote from "./Component/UpdateNote";
import ReadNote from "./Component/ReadNote";
import { Cards } from "./Cards";
import { Login } from "./Component/Login";
import Register from "./Component/Register";
import Home from "./Home";


function App() {
  return (
    

    <Router>
      <MyHeader />
       
      <div className="container py-4">
        <Routes>
          <Route path="/login" element={<Home />} />
          <Route path="/register" element={<Home />} />
          <Route path="/" element={<Home/>} />
          <Route path="/showAll" element={<Cards/>} />
          <Route path="/create" element={<AddNote/>} />
          <Route path="/update/:id" element={<UpdateNote />} />
          <Route path="/read/:id" element={<ReadNote />} />
        </Routes>
      </div>
    </Router>
  );
}

export default App;
