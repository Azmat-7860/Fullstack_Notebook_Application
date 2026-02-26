import axios from "axios";
import {  useNavigate } from "react-router-dom";
import { toast, ToastContainer } from "react-toastify";

export const Login = () => {

    const navigate = useNavigate();
    const handleSubmit = async (e) => {
        e.preventDefault();

        const formdata = new FormData(e.target);
        const userData = {
            userEmail: formdata.get("gmail"),
            userPassword: formdata.get("password")
        }

        try {
            const response = await axios.post("http://localhost:9999/Notebook/auth/login", userData);
            // console.log(response.data);
            const data = response.data;
            localStorage.setItem("token",data.token);
            localStorage.setItem("email",data.userEmail);
            localStorage.setItem("name",data.userName);
            localStorage.setItem("id",data.userId);
            toast.success("Login Successfull")
            navigate("/showAll");   
            e.target.reset();
        } catch (error) {
            toast.error(error.response)
        }
    }
    return (
        <div className=" p-4 text-start text-primary">
            <ToastContainer />
            <h3 className="fw-bold mb-3 text-primary">Welcome Back </h3>

            <form onSubmit={handleSubmit}>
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


                <div className="text-center">
                    <button type="submit" className="btn btn-primary px-5 py-2">
                        Sign In
                    </button>
                </div>
            </form>
        </div>
    )
}
