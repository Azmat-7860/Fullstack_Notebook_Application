import React, { useState } from 'react'
import { Login } from './Component/Login';
import Register from './Component/Register';
import { Link, useLocation } from 'react-router-dom';

const Home = () => {
    const location = useLocation();
    const showLogin = location.pathname === "/login";
    
    return (
        <div className="homepage row p-3 d-flex justify-content-center align-items-center">
            <div className="bannerbox col-6 d-none d-md-block border-danger">
                <div className="bannertext h-100 d-flex flex-column justify-content-center">
                    <h1 className=' text-secondary fw-bolder text-black' style={{ fontSize: "4.1rem" }}>
                        MyNoteBook
                    </h1>
                    <h3>
                        Keep Your Notes Smart & Simple
                    </h3>

                </div>

            </div>

            <div className="secbox col-12 col-md-6 d-flex flex-column justify-content-center align-items-center " style={{ maxHeight: "70vh" }}>
                <div className='border border-1 border-secondary p-4 rounded-3 w-75'>
                    <h3 className='fw-bolder text-black '>Organize Your Ideas Easily</h3>
                    <div className='formbox  d-flex flex-column justify-content-center align-items-center'>
                        <div className="buttonbox row gap-2 w-100 d-flex justify-content-center">

                            {/* Login Button */}
                            <Link
                                to="/login"
                                // onClick={() => setShowLogin(true)}
                                className={`col-5 text-center fw-bold text-decoration-none p-2 rounded-2 border border-secondary 
      ${showLogin ? "bg-primary text-white" : " text-dark"}`}
                                style={{ cursor: "pointer" }}
                            >
                                Sign In
                            </Link>

                            {/* Register Button */}
                            <Link
                                to="/register"
                                // onClick={() => setShowLogin(false)}
                                className={`col-5 text-center fw-bold text-decoration-none p-2 rounded-2 border border-secondary 
      ${!showLogin ? "bg-primary text-white" : " text-dark"}`}
                                style={{ cursor: "pointer" }}
                            >
                                Register
                            </Link>

                        </div>

                        <div className="myform w-100">
                            {showLogin ? <Login /> : <Register />}
                        </div>

                    </div>
                </div>

            </div>
        </div>

    )
}

export default Home