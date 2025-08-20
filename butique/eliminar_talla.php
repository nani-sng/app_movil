<?php
include("conexion.php");

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $id_talla = $_POST["id_talla"];

    $sql = "DELETE FROM tallas WHERE id_talla = ?";
    $stmt = $conn->prepare($sql);
    $stmt->bind_param("i", $id_talla);

    if ($stmt->execute()) {
        echo "Talla eliminada correctamente";
    } else {
        echo "Error al eliminar la talla";
    }

    $stmt->close();
    $conn->close();
}
?>
