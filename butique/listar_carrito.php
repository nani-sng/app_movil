<?php
include("conexion.php");

$id_usuario = $_GET['id_usuario'];

$sql = "SELECT id, nombre, descripcion, cantidad, nombre_talla, nombre_categoria, imagen, precio
        FROM carrito WHERE id_usuario = ?";
$stmt = $conn->prepare($sql);
$stmt->bind_param("i", $id_usuario);
$stmt->execute();
$result = $stmt->get_result();

$carrito = array();
while ($row = $result->fetch_assoc()) {
    $carrito[] = $row;
}

echo json_encode($carrito);
?>