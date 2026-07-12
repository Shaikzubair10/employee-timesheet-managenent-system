import axios from "axios";

const API_URL = "http://localhost:8080/auth";

export const signupUser = async (signupData) => {

    const response = await axios.post(
        `${API_URL}/signup`,
        signupData
    );

    return response.data;
};