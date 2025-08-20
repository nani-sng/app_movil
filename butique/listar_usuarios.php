<?php
header('Content-Type: application/json; charset=utf-8');
include 'conexion.php';

$sql = "SELECT id, nombre, apellidos, telefono, usuario, pass FROM usuarios";
$resultado = $conn->query($sql);

$usuarios = array();

if ($resultado->num_rows > 0) {
    while ($fila = $resultado->fetch_assoc()) {
        $usuarios[] = $fila;
    }
}

echo json_encode($usuarios);

$conn->close();
?>
