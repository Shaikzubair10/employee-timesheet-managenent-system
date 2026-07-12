import "../styles/LoginPage.css";

function AuthCard({ children }) {

    return (

        <div className="login-container">

            {children}

        </div>

    );
}

export default AuthCard;