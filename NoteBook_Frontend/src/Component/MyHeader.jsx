import { useState } from 'react';
import { FaHamburger } from 'react-icons/fa';
import { Link } from 'react-router-dom';
import { toast } from 'react-toastify';

const MyHeader = () => {
  const [menu, setMenu] = useState(false);
  const handleLogout = () => {
    const jwtToken = localStorage.getItem("token");
    if (jwtToken) {
      toast.success("We will miss you 😢");
      localStorage.clear();
      window.location.href = "/login";
    }

  }
  const toggelMenu = () => {
    setMenu(!menu);
  };
  return (
    <div className="container nav-container  p-3 ">
      <div className="row">
        {/* Left section */}
        <div className="col-6">
          <Link to="/" className="logo text-primary text-start text-decoration-none ">My-Notebook</Link>
        </div>

        {/* Right section - Search Bar */}
        <div className="col-6">
          <div className={menu ? " right-mob " : "right-sec"}>
            <ul className="myNav ml-4">
              <li className="nav-item">
                <a href="/showAll" className="nav-link text-black">
                  All Notes
                </a>
              </li>
              <li className="nav-item">
                <a href="/create" className="nav-link text-black">
                  Create Note
                </a>
              </li>
            </ul>
            <form className="d-flex">
              <input
                onChange={e => setText(e.target.value)}
                name="searchIndex"
                type="text"
                className="form-control me-2"
                placeholder="Find Your Notebook"
              />

            </form>
            <Link className="btn btn-outline-danger fw-bold " onClick={handleLogout}>
              Logout
            </Link>
          </div>
          <div className="right-btn ">
            <FaHamburger
              size={30}
              className="text-primary"
              onClick={toggelMenu}
            />
          </div>
        </div>
      </div>
    </div>
  )
}

export default MyHeader