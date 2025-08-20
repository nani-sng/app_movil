<?php
include("conexion.php");

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    // Recibir datos y limpiar espacios
    $usuario = isset($_POST['usuario']) ? trim($_POST['usuario']) : '';
    $pass = isset($_POST['pass']) ? trim($_POST['pass']) : '';

    if (empty($usuario) || empty($pass)) {
        echo "Faltan datos";
        exit;
    }

    // Preparar consulta
    $sql = "SELECT pass FROM administradores WHERE usuario = ? LIMIT 1";
    $stmt = $conn->prepare($sql);
    if (!$stmt) {
        echo "Error en la consulta";
        exit;
    }
    $stmt->bind_param("s", $usuario);
    $stmt->execute();
    $resultado = $stmt->get_result();

    if ($resultado->num_rows === 1) {
        $fila = $resultado->fetch_assoc();
        $passBD = trim($fila['pass']);

        // Comparar contraseñas (texto plano)
        if ($passBD === $pass) {
            echo "admin";
        } else {
            echo "Contraseña incorrecta";
        }
    } else {
        echo "Usuario no encontrado";
    }

    $stmt->close();
    $conn->close();
} else {
    echo "Acceso denegado";
}
?>
