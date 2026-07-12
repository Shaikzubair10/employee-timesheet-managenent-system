import React, { useState } from "react";
import { applyLeave } from "../services/leaveService";
import "../styles/ApplyLeave.css";

function ApplyLeavePage() {

    const [leave, setLeave] = useState({
        leaveType: "",
        startDate: "",
        endDate: "",
        reason: "",
        employee: {
            employeeId: localStorage.getItem("employeeId")
        }
    });

    const handleChange = (e) => {

        setLeave({
            ...leave,
            [e.target.name]: e.target.value
        });
    };

    const handleSubmit = async (e) => {

        e.preventDefault();

        try {

            await applyLeave(leave);

            alert("Leave Applied Successfully");

            setLeave({
                leaveType: "",
                startDate: "",
                endDate: "",
                reason: "",
                employee: {
                    employeeId: localStorage.getItem("employeeId")
                }
            });

        } catch (error) {

            console.error(error);
            alert("Failed to Apply Leave");
        }
    };

    return (

        <div className="leave-container">

            <h2>Apply Leave</h2>

            <form onSubmit={handleSubmit}>

                <select
                    name="leaveType"
                    value={leave.leaveType}
                    onChange={handleChange}
                    required
                >
                    <option value="">
                        Select Leave Type
                    </option>

                    <option value="CASUAL">
                        Casual Leave
                    </option>

                    <option value="SICK">
                        Sick Leave
                    </option>

                    <option value="EARNED">
                        Earned Leave
                    </option>

                </select>

                <input
                    type="date"
                    name="startDate"
                    value={leave.startDate}
                    onChange={handleChange}
                    required
                />

                <input
                    type="date"
                    name="endDate"
                    value={leave.endDate}
                    onChange={handleChange}
                    required
                />

                <textarea
                    name="reason"
                    placeholder="Reason"
                    value={leave.reason}
                    onChange={handleChange}
                    required
                />

                <button type="submit">
                    Apply Leave
                </button>

            </form>

        </div>
    );
}

export default ApplyLeavePage;