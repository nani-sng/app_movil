<?php
include("conexion.php");

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $id = $_POST['id'];

    // Primero buscamos la ruta de la imagen para borrarla del servidor
    $consultaImagen = "SELECT imagen FROM productos WHERE id = '$id'";
    $resultado = mysqli_query($conn, $consultaImagen);

    if ($fila = mysqli_fetch_assoc($resultado)) {
        $rutaImagen = $fila['imagen'];
        if (file_exists($rutaImagen)) {
            unlink($rutaImagen); // Eliminar imagen física
        }
    }

    // Luego eliminamos el registro
    $sql = "DELETE FROM productos WHERE id = '$id'";

    if (mysqli_query($conn, $sql)) {
        echo "Producto eliminado correctamente";
    } else {
        echo "Error al eliminar: " . mysqli_error($conn);
    }

    mysqli_close($conn);
} else {
    echo "Acceso denegado";
}
?>
