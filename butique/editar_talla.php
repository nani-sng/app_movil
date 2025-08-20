<?php
include("conexion.php");

if ($_SERVER["REQUEST_METHOD"] == "POST") {
    $id_talla = $_POST["id_talla"];
    $nombre_talla = $_POST["nombre_talla"];

    $sql = "UPDATE tallas SET nombre_talla = ? WHERE id_talla = ?";
    $stmt = $conn->prepare($sql);
    $stmt->bind_param("si", $nombre_talla, $id_talla);

    if ($stmt->execute()) {
        echo "Talla actualizada correctamente";
    } else {
        echo "Error al actualizar la talla";
    }

    $stmt->close();
    $conn->close();
}
?>
