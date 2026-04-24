import { useState } from "react";
import { loginUsuario } from "../service/loginService";

function Login() {

    const [username, setUsername] = useState("");
    const [password, setPassword] = useState("");
    const [mensaje, setMensaje] = useState("");
    const [tipoMensaje, setTipoMensaje] = useState("");

    const iniciarSesion = async (e) => {
        e.preventDefault();

        try {
            // 1. Guardamos la respuesta del servidor
            const respuesta = await loginUsuario(username, password);

            // 2. Validamos el contenido del String que viene de Java
            // Nota: Asegúrate de que 'respuesta' sea el String directamente. 
            // Si usas Axios, probablemente sea 'respuesta.data'
            if (respuesta === "Ingreso exitoso") {
                setMensaje("Ingreso exitoso");
                setTipoMensaje("success");
            } else {
                // Si el backend mandó el mensaje de error, lo mostramos aquí
                setMensaje(respuesta);
                setTipoMensaje("danger");
            }

        } catch (error) {
            // Esto solo se ejecutará si el servidor está caído (Error 500, 404, etc.)
            setMensaje("Error de conexión con el servidor");
            setTipoMensaje("danger");
        }
    };

    return (
        <div className="container vh-100 d-flex justify-content-center align-items-center">

            <div className="card p-4 shadow" style={{ width: "400px" }}>

                <h2 className="text-center mb-4">Login</h2>

                {mensaje && (
                    <div className={`alert alert-${tipoMensaje}`}>
                        {mensaje}
                    </div>
                )}

                <form onSubmit={iniciarSesion}>

                    <input
                        type="text"
                        className="form-control mb-3"
                        placeholder="Usuario"
                        value={username}
                        onChange={(e) => setUsername(e.target.value)}
                    />

                    <input
                        type="password"
                        className="form-control mb-3"
                        placeholder="Contraseña"
                        value={password}
                        onChange={(e) => setPassword(e.target.value)}
                    />

                    <button className="btn btn-primary w-100">
                        Ingresar
                    </button>

                </form>

            </div>

        </div>
    );
}

export default Login;