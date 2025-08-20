<?php
include 'conexion.php'; // conexión a la base de datos

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    if (isset($_POST['id']) && !empty($_POST['id'])) {
        $id = intval($_POST['id']);

        $sql = "DELETE FROM usuarios WHERE id = ?";
        $stmt = $conn->prepare($sql);
        $stmt->bind_param("i", $id);

        if ($stmt->execute()) {
            echo "Usuario eliminado";
        } else {
            echo "Error al eliminar usuario";
        }

        $stmt->close();
    } else {
        echo "ID inválido";
    }
} else {
    echo "Método no permitido";
}

$conn->close();
?>
