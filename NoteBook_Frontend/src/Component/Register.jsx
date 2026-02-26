import axios from 'axios';
import { useNavigate } from 'react-router-dom';
import { toast, ToastContainer } from 'react-toastify';

//Here we have to check is email and password is vaild or not.

const Register = () => {
    const navigate = useNavigate();
    const handleSubmit = async (e) => {
        e.preventDefault();

        const formData = new FormData(e.target);
        const data = {
            name: formData.get("name"),
            gmail: formData.get("gmail"),
            password: formData.get("password"),
            role: formData.get("role"),
        };

        try {

            const res = await axios.post("http://localhost:9999/Notebook/auth/register", data);
            toast.success(res.data);
            // window.location.href = "/login"
            navigate("/login")
            e.target.reset();
          
        } catch (error) {
            console.error("Registration error:", error);
            toast.error("Error in registration, please try again.");
        }
    };

    return (
        <div className=" w-100 p-4 text-start text-primary ">
            <ToastContainer />
            <h3 className="fw-bold mb-3 text-primary">Create Your Profile </h3>

            <form onSubmit={handleSubmit} >
                <div className="mb-3">
                    <label className="form-label fw-bold">Full Name</label>
                    <input
                        type="text"
                        className="form-control"
                        name="name"
                        required
                    />
                </div>
                <div className="mb-3">
                    <label className="form-label fw-bold">Email Address</label>
                    <input
                        type="email"
                        className="form-control"
                        name="gmail"
                        required
                    />
                    <div id="emailHelp" className="form-text ">We'll never share your email with anyone else.</div>
                </div>
                <div className="mb-3">
                    <label className="form-label fw-bold">Password</label>
                    <input
                        type="password"
                        className="form-control"
                        name="password"
                        required
                    />
                </div>
                <div className="mb-3">
                    <label className="form-label fw-bold">Role</label><br />

                    <div className="form-check form-check-inline">
                        {/* Change type to "radio" and add name="role" */}
                        <input
                            className="form-check-input"
                            type="radio"
                            name="role"
                            id="inlineRadio1"
                            value="user"
                        />
                        <label className="form-check-label mx-2 text-secondary mt-1" htmlFor="inlineRadio1">
                            User
                        </label>
                    </div>

                    <div className="form-check form-check-inline">
                        {/* Use the exact same name="role" here to group them */}
                        <input
                            className="form-check-input"
                            type="radio"
                            name="role"
                            id="inlineRadio2"
                            value="admin"
                        />
                        <label className="form-check-label mx-2 text-secondary mt-1" htmlFor="inlineRadio2">
                            Admin
                        </label>
                    </div>
                </div>


                <div className="text-center">
                    <button type="submit" className="btn btn-primary px-5 py-2">
                        Register
                    </button>
                </div>
            </form>
        </div>
    )
}

export default Register;