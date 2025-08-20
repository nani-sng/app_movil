<?php
include("conexion.php");

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $id = $_POST['id'];
    $nombre = $_POST['nombre'];
    $descripcion = $_POST['descripcion'];
    $nombre_talla = $_POST['nombre_talla'];
    $cantidad = $_POST['cantidad'];
    $nombre_categoria = $_POST['nombre_categoria'];
    $precio = $_POST['precio']; // Nuevo campo

    // Si se proporciona imagen nueva
    if (isset($_POST['imagen']) && !empty($_POST['imagen'])) {
        $imagen = $_POST['imagen'];
        $nombre_imagen = uniqid() . ".jpg";
        $ruta_imagen = "imagenes/" . $nombre_imagen;

        if (!file_put_contents($ruta_imagen, base64_decode($imagen))) {
            echo "No se pudo guardar la nueva imagen";
            exit;
        }

        $sql = "UPDATE productos SET 
                    nombre='$nombre', 
                    descripcion='$descripcion', 
                    nombre_talla='$nombre_talla', 
                    cantidad='$cantidad', 
                    nombre_categoria='$nombre_categoria', 
                    precio='$precio', 
                    imagen='$ruta_imagen' 
                WHERE id='$id'";
    } else {
        // Sin actualizar la imagen
        $sql = "UPDATE productos SET 
                    nombre='$nombre', 
                    descripcion='$descripcion', 
                    nombre_talla='$nombre_talla', 
                    cantidad='$cantidad', 
                    nombre_categoria='$nombre_categoria', 
                    precio='$precio' 
                WHERE id='$id'";
    }

    if (mysqli_query($conn, $sql)) {
        echo "Producto actualizado correctamente";
    } else {
        echo "No se pudo editar el producto";
    }

    mysqli_close($conn);
} else {
    echo "Acceso denegado";
}
