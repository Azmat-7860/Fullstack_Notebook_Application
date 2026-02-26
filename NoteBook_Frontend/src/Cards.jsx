import React, { useEffect, useState } from 'react';
import axios from 'axios';
import Card from './Component/Card';
import { toast } from 'react-toastify';
import { useNavigate } from 'react-router-dom';

export const Cards = () => {
  const navigate = useNavigate();
  const jwtToken = localStorage.getItem("token");
  const [notes, setNotes] = useState([]);

  useEffect(() => {
    if (jwtToken) {
      fetchNotes();
    }
    else {
      navigate("/login");
      toast.error("Session expired. Please Login again.");

    }
  }, []);

  const fetchNotes = async () => {
    try {
      const response = await axios.get("http://localhost:9999/Notebook/notes/showAll", {
        headers: {
          Authorization: `Bearer ${jwtToken}`
        }
      })
      setNotes(response.data);
      console.log(response.data);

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
    <div className="container d-flex flex-wrap justify-content-center gap-3">

      {notes.length === 0 && <p>No notes found</p>}

      {notes.map((note) => (
        <Card key={note.noteId} note={note} />
      ))}
    </div>
  );
};
