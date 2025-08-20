<?php
header('Content-Type: application/json');
include 'conexion.php';

$sql = "SELECT id_talla, nombre_talla FROM tallas";
$result = $conn->query($sql);

$tallas = [];

if ($result) {
    while ($row = $result->fetch_assoc()) {
        $tallas[] = $row;
    }
    echo json_encode($tallas);
} else {
    http_response_code(500);
    echo json_encode(["error" => "Error en la consulta"]);
}

$conn->close();
?>
