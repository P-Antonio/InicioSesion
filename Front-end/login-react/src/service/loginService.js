import axios from "axios";

const API_URL = "http://localhost:8080";

export const loginUsuario = async (username, password) => {

    const response = await axios.post(`${API_URL}/LogIn`, {
        username,
        password
    });

    return response.data;
};