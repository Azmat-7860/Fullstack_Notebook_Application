import axios from "axios";
import React, { useState } from "react";
import { useNavigate } from "react-router-dom";
import { toast, ToastContainer } from "react-toastify";


const AddNote = () => {
 const token = localStorage.getItem("token");
 const navigate = useNavigate();
 if(!token){
  toast.error("Session expired. Please Login again.");
  window.location.href = "/login";
 }
  const handleSubmit = async (e) => {
    e.preventDefault();
    const formData = new FormData(e.target);
    const note = {
      noteTitle: formData.get("title"),
      noteContent : formData.get("content"),
      createdBy : localStorage.getItem("id")
    }
    try {
      const res =await axios.post("http://localhost:9999/Notebook/notes/createOne",note,{
        headers:{
          Authorization : `Bearer ${token}` 
        }
      })
      // console.log(res);
      toast.success(res.data)
        navigate("/showAll");
      
    } catch (error) {
      if (error.response?.status === 401 || error.response?.status === 403) {
              localStorage.clear();
              navigate("/login");   // 🔁 go to login
              toast.error("Session expired. Please Login again.");
            }
            console.log(error);
      
      
    }

  };

  return (
    <div className="container-fluid form-bg d-flex align-items-center justify-content-center min-vh-100">
      <ToastContainer/>
      <div className="card shadow-lg p-4 add-form text-start text-primary">
        <h2 className="text-center fw-bold mb-4 text-primary">Create Note</h2>

        <form onSubmit={handleSubmit}>
          <div className="mb-3"> 
            <label className="form-label fw-bold">Title</label>
            <input
              type="text"
              className="form-control"
              name="title"
              // value={note.title}
             
              placeholder="Enter note title..."
              required
            />
          </div>

          <div className="mb-3">
            <label className="form-label fw-bold">Note</label>
            <textarea
              className="form-control"
              name="content"
              rows="5"
              // value={note.content}
              placeholder="Write your note here..."
              required
            ></textarea>
          </div>

          <div className="text-center">
            <button type="submit" className="btn btn-primary px-5 py-2">
              Save Note
            </button>
          </div>
        </form>
      </div>
    </div>
  );
};

export default AddNote;
