<?php
include("conexion.php");

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $nombre = isset($_POST['nombre']) ? trim($_POST['nombre']) : '';
    $usuario = isset($_POST['usuario']) ? trim($_POST['usuario']) : '';
    $password = isset($_POST['password']) ? trim($_POST['password']) : '';

    if (empty($nombre) || empty($usuario) || empty($password)) {
        echo "Faltan datos";
        exit;
    }

    // Verificar si usuario ya existe
    $checkSql = "SELECT usuario FROM administradores WHERE usuario = ? LIMIT 1";
    $stmtCheck = $conn->prepare($checkSql);
    if (!$stmtCheck) {
        echo "Error en la consulta";
        exit;
    }
    $stmtCheck->bind_param("s", $usuario);
    $stmtCheck->execute();
    $resultCheck = $stmtCheck->get_result();

    if ($resultCheck->num_rows > 0) {
        echo "Usuario ya existe";
        $stmtCheck->close();
        $conn->close();
        exit;
    }
    $stmtCheck->close();

    // Insertar nuevo administrador
    $sql = "INSERT INTO administradores (nombre, usuario, pass) VALUES (?, ?, ?)";
    $stmt = $conn->prepare($sql);
    if (!$stmt) {
        echo "Error en la consulta";
        exit;
    }
    $stmt->bind_param("sss", $nombre, $usuario, $password);
    if ($stmt->execute()) {
        echo "success";
    } else {
        echo "Error al agregar administrador";
    }

    $stmt->close();
    $conn->close();
} else {
    echo "Acceso denegado";
}
?>
