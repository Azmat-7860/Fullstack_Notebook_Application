import React from 'react'

 const UpdateNote = () => {
  return (
    <div className="container-fluid form-bg d-flex align-items-center justify-content-center min-vh-100">
      <div className="card shadow-lg p-4 add-form ">
        <h2 className="text-center fw-bold mb-4 text-primary">Update Note</h2>

        <form >
          <div className="mb-3">
            <label className="form-label fw-bold">Title</label>
            <input
              type="text"
              className="form-control"
              name="title"
            //   value={note.title}
       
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
            //   value={}
             
              placeholder="Write your note here..."
              required
            ></textarea>
          </div>

          <div className="text-center">
            <button type="submit" className="btn btn-primary px-5 py-2">
              Update
            </button>
          </div>
        </form>
      </div>
    </div>
  )
}
export default UpdateNote