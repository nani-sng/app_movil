<?php
include("conexion.php");

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $id_usuario = isset($_POST['id_usuario']) ? intval($_POST['id_usuario']) : 0;
    $id_producto = isset($_POST['id_producto']) ? intval($_POST['id_producto']) : 0;

    if ($id_usuario > 0 && $id_producto > 0) {
        $sql = "DELETE FROM carrito WHERE id_usuario = ? AND id_producto = ?";
        if ($stmt = $conn->prepare($sql)) {
            $stmt->bind_param("ii", $id_usuario, $id_producto);
            if ($stmt->execute()) {
                echo json_encode(["estado" => "ok", "mensaje" => "Producto quitado del carrito"]);
            } else {
                echo json_encode(["estado" => "error", "mensaje" => "Error al eliminar producto"]);
            }
            $stmt->close();
        } else {
            echo json_encode(["estado" => "error", "mensaje" => "Error en la consulta"]);
        }
    } else {
        echo json_encode(["estado" => "error", "mensaje" => "Datos inválidos"]);
    }
} else {
    echo json_encode(["estado" => "error", "mensaje" => "Acceso denegado"]);
}

$conn->close();
?>
