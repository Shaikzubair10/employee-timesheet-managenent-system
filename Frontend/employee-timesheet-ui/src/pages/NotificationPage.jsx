import { useEffect, useState } from "react";
import { getMyNotifications } from "../services/notificationService";
import "../styles/NotificationPage.css";

function NotificationPage() {

    const [notifications, setNotifications] = useState([]);

    useEffect(() => {
        loadNotifications();
    }, []);

    const loadNotifications = async () => {

        try {

            const data = await getMyNotifications();
            setNotifications(data);

        } catch (error) {

            console.error(error);
            alert("Failed To Load Notifications");

        }

    };

    return (

        <div className="notification-container">

            <div className="notification-card">

                <h1>My Notifications</h1>

                {notifications.length === 0 ? (

                    <p>No Notifications Found</p>

                ) : (

                    notifications.map((notification) => (

                        <div
                            key={notification.notificationId}
                            className="notification-item"
                        >

                            <p>{notification.message}</p>

                            <small>

                                {notification.createdDate}

                            </small>

                        </div>

                    ))

                )}

            </div>

        </div>

    );

}

export default NotificationPage;