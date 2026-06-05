import { Link } from "react-router-dom";

export const PaymentPage = () => {

    return (
        <div className="container mt-5">
            <h3>Payment Module Disabled</h3>

            <p>
                Stripe and Okta authentication have been removed for local project testing.
            </p>

            <Link
                className="btn main-color text-white"
                to="/search"
            >
                Explore Books
            </Link>
        </div>
    );
}