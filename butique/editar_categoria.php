<?php
header('Content-Type: application/json');
include 'conexion.php';

function guardarImagen($base64) {
    $rutaCarpeta = "iconos/";
    if (!is_dir($rutaCarpeta)) {
        mkdir($rutaCarpeta, 0755, true);
    }

    $nombreArchivo = uniqid("cat_") . ".jpg";
    $rutaCompleta = $rutaCarpeta . $nombreArchivo;

    $imagenDecodificada = base64_decode($base64);
    file_put_contents($rutaCompleta, $imagenDecodificada);

    return $nombreArchivo;
}

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $id = $_POST['id_categoria'] ?? '';
    $nombre = $_POST['nombre_categoria'] ?? '';
    $imagenBase64 = $_POST['imagen'] ?? '';

    if (empty($id) || empty(trim($nombre))) {
        echo json_encode(["error" => "ID y nombre de categoría son obligatorios."]);
        exit;
    }

    $sql = '';
    $params = [];
    $types = '';

    if (!empty($imagenBase64)) {
        $nombreArchivo = guardarImagen($imagenBase64);
        $sql = "UPDATE categorias SET nombre_categoria = ?, imagen = ? WHERE id_categoria = ?";
        $types = "ssi";
        $params = [$nombre, $nombreArchivo, $id];
    } else {
        $sql = "UPDATE categorias SET nombre_categoria = ? WHERE id_categoria = ?";
        $types = "si";
        $params = [$nombre, $id];
    }

    $stmt = $conn->prepare($sql);
    if (!$stmt) {
        echo json_encode(["error" => "Error al preparar la consulta: " . $conn->error]);
        exit;
    }

    $stmt->bind_param($types, ...$params);

    if ($stmt->execute()) {
        echo json_encode(["success" => "Categoría actualizada correctamente"]);
    } else {
        echo json_encode(["error" => "Error al actualizar la categoría"]);
    }

    $stmt->close();
} else {
    echo json_encode(["error" => "Método no permitido"]);
}

$conn->close();
?>
