<?php
header('Content-Type: application/json');
include 'conexion.php';

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $id = $_POST['id_categoria'] ?? '';

    if (empty($id)) {
        echo json_encode(["error" => "ID de categoría es obligatorio."]);
        exit;
    }

    $id = intval($id);

    // Obtener imagen para borrar archivo
    $queryImg = $conn->prepare("SELECT imagen FROM categorias WHERE id_categoria = ?");
    $queryImg->bind_param("i", $id);
    $queryImg->execute();
    $result = $queryImg->get_result();

    if ($result->num_rows === 0) {
        echo json_encode(["error" => "Categoría no encontrada."]);
        exit;
    }

    $row = $result->fetch_assoc();
    $nombreArchivo = $row['imagen'];

    $stmt = $conn->prepare("DELETE FROM categorias WHERE id_categoria = ?");
    $stmt->bind_param("i", $id);

    if ($stmt->execute()) {
        if (!empty($nombreArchivo)) {
            $rutaArchivo = "iconos/" . $nombreArchivo;
            if (file_exists($rutaArchivo)) {
                unlink($rutaArchivo);
            }
        }
        echo json_encode(["success" => "Categoría eliminada correctamente."]);
    } else {
        echo json_encode(["error" => "Error al eliminar la categoría."]);
    }

    $stmt->close();
    $queryImg->close();
} else {
    echo json_encode(["error" => "Método no permitido."]);
}

$conn->close();
?>