import { TbHttpDelete } from "react-icons/tb";
import { Link } from "react-router-dom";


const Card = ({note}) => {

    const id = 1; // Example ID, replace with actual note ID when implementing
    return (


        <div className="note-card-container">
            <div className="note-card shadow-lg border-0 rounded-4 p-4">
                {/* Header */}
                <div className="d-flex justify-content-between align-items-center mb-2">
                    <h5 className="text-primary fw-bold m-0">" {note.noteTitle} "</h5>
                    <TbHttpDelete className="delete-icon" size={26} title="Delete Note" />
                </div>

                {/* Note content */}
                <p className="text-secondary small mb-4 text-start">
                   {note.noteContent}
                </p>

                {/* Buttons */}
                <div className="d-flex justify-content-around">
                    <Link  to={`/update/${id}`}  className="btn btn-outline-info fw-bold px-4">Edit</Link>
                    <Link  to={`/read/${id}`}  className="btn btn-outline-success fw-bold px-4">Read</Link>
                </div>
            </div>
        </div>
    )
}
export default Card
