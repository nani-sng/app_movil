<?php
include("conexion.php");

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $nombre = $_POST['nombre'];
    $descripcion = $_POST['descripcion'];
    $nombre_talla = $_POST['nombre_talla'];
    $cantidad = $_POST['cantidad'];
    $nombre_categoria = $_POST['nombre_categoria'];
    $precio = $_POST['precio']; // Nuevo campo
    $imagen = $_POST['imagen'];

    // Generar nombre único para la imagen y ruta donde se guardará
    $nombre_imagen = uniqid() . ".jpg";
    $ruta_imagen = "imagenes/" . $nombre_imagen;

    // Decodificar base64 y guardar imagen en carpeta
    if (!file_put_contents($ruta_imagen, base64_decode($imagen))) {
        echo "Error al guardar la imagen";
        exit;
    }

    // Insertar datos en la tabla productos (ahora incluye precio)
    $sql = "INSERT INTO productos (nombre, descripcion, nombre_talla, cantidad, nombre_categoria, precio, imagen)
            VALUES ('$nombre', '$descripcion', '$nombre_talla', '$cantidad', '$nombre_categoria', '$precio', '$ruta_imagen')";

    if (mysqli_query($conn, $sql)) {
        echo "Datos insertados[]";
    } else {
        echo "Error al insertar: " . mysqli_error($conn);
    }

    mysqli_close($conn);
} else {
    echo "Acceso denegado";
}
?>
