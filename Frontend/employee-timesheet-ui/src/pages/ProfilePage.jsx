import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import {
    getMyProfile,
    updateMyProfile
} from "../services/profileService";
import "../styles/ProfilePage.css";

function ProfilePage() {

    const navigate = useNavigate();

    const [profile, setProfile] = useState({

        employeeId: "",
        employeeName: "",
        email: "",
        phoneNumber: "",
        designation: "",
        shift: "",
        departmentName: "",
        roleName: ""

    });

    useEffect(() => {

        loadProfile();

    }, []);

    const loadProfile = async () => {

        try {

            const data = await getMyProfile();

            setProfile(data);

        } catch (error) {

            console.error(error);

            alert("Failed To Load Profile");
        }

    };

    const handleChange = (e) => {

        setProfile({

            ...profile,

            [e.target.name]: e.target.value

        });

    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        try {

            await updateMyProfile({

                phoneNumber: profile.phoneNumber,
                designation: profile.designation,
                shift: profile.shift

            });

            alert("Profile Updated Successfully");

            loadProfile();

        } catch (error) {

            console.error(error);

            alert("Failed To Update Profile");

        }

    };

    return (

        <div className="profile-container">

            <div className="profile-card">

                <h1>My Profile</h1>

                <form onSubmit={handleSubmit}>

                    <label>Employee ID</label>
                    <input
                        type="text"
                        value={profile.employeeId}
                        disabled
                    />

                    <label>Employee Name</label>
                    <input
                        type="text"
                        value={profile.employeeName}
                        disabled
                    />

                    <label>Email</label>
                    <input
                        type="email"
                        value={profile.email}
                        disabled
                    />

                    <label>Phone Number</label>
                    <input
                        type="text"
                        name="phoneNumber"
                        value={profile.phoneNumber}
                        onChange={handleChange}
                    />

                    <label>Designation</label>
                    <input
                        type="text"
                        name="designation"
                        value={profile.designation}
                        onChange={handleChange}
                    />

                    <label>Shift</label>
                    <input
                        type="text"
                        name="shift"
                        value={profile.shift}
                        onChange={handleChange}
                    />

                    <label>Department</label>
                    <input
                        type="text"
                        value={profile.departmentName}
                        disabled
                    />

                    <label>Role</label>
                    <input
                        type="text"
                        value={profile.roleName}
                        disabled
                    />

                    <button type="submit">

                        Update Profile

                    </button>

                    <button
                        type="button"
                        onClick={() => navigate("/change-password")}
                    >

                        Change Password

                    </button>

                    <button
                        type="button"
                        onClick={() => navigate("/notifications")}
                    >

                        My Notifications

                    </button>

                </form>

            </div>

        </div>

    );

}

export default ProfilePage;