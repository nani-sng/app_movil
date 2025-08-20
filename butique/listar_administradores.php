<?php
header('Content-Type: application/json; charset=utf-8');
include("conexion.php");

$sql = "SELECT nombre, usuario FROM administradores";
$result = $conn->query($sql);

$admins = [];
if ($result) {
    while ($row = $result->fetch_assoc()) {
        $admins[] = [
            "nombre" => $row['nombre'],
            "usuario" => $row['usuario']
        ];
    }
}

echo json_encode($admins);
$conn->close();
?>
