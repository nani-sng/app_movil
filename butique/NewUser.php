<?php
include 'conexion.php'; // Asegúrate de que este archivo contiene $conn con la conexión activa

// Recibir datos desde POST
$nombre     = isset($_POST['nombre']) ? mysqli_real_escape_string($conn, $_POST['nombre']) : '';
$apellidos  = isset($_POST['apellidos']) ? mysqli_real_escape_string($conn, $_POST['apellidos']) : '';
$telefono   = isset($_POST['telefono']) ? mysqli_real_escape_string($conn, $_POST['telefono']) : '';
$usuario    = isset($_POST['usuario']) ? mysqli_real_escape_string($conn, $_POST['usuario']) : '';
$pass       = isset($_POST['pass']) ? mysqli_real_escape_string($conn, $_POST['pass']) : '';

// Validar que no falte ningún dato
if (empty($nombre) || empty($apellidos) || empty($telefono) || empty($usuario) || empty($pass)) {
    echo "Faltan datos requeridos";
    exit;
}

// Verificar si el usuario ya existe
$sql_check = "SELECT * FROM usuarios WHERE usuario = '$usuario'";
$result = mysqli_query($conn, $sql_check);

if (mysqli_num_rows($result) > 0) {
    echo "El usuario ya existe";
    exit;
}

// Insertar usuario nuevo
$sql = "INSERT INTO usuarios (nombre, apellidos, telefono, usuario, pass)
        VALUES ('$nombre', '$apellidos', '$telefono', '$usuario', '$pass')";

if (mysqli_query($conn, $sql)) {
    echo "Datos insertados[]"; // Coincide con lo que espera tu app Android
} else {
    echo "Error al insertar: " . mysqli_error($conn);
}

mysqli_close($conn);
?>
