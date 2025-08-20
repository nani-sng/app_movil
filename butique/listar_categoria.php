<?php
header('Content-Type: application/json');
include 'conexion.php';

$sql = "SELECT id_categoria, nombre_categoria, imagen FROM categorias";
$result = $conn->query($sql);

$categorias = [];

if ($result) {
    while ($row = $result->fetch_assoc()) {
        $categorias[] = [
            "id_categoria" => $row["id_categoria"],
            "nombre_categoria" => $row["nombre_categoria"],
            "imagen" => $row["imagen"]  // sólo nombre del archivo
        ];
    }
    echo json_encode($categorias);
} else {
    http_response_code(500);
    echo json_encode(["error" => "Error en la consulta"]);
}

$conn->close();
?>
