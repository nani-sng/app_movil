<?php
include("conexion.php");

$sql = "SELECT id, nombre, descripcion, nombre_talla, cantidad, nombre_categoria, precio, imagen FROM productos";
$result = mysqli_query($conn, $sql);

$productos = array();

if ($result) {
    while ($row = mysqli_fetch_assoc($result)) {
        $imagenBase64 = "";

        if (!empty($row['imagen']) && file_exists($row['imagen'])) {
            $imagenData = file_get_contents($row['imagen']);
            $imagenBase64 = base64_encode($imagenData);
        }

        $productos[] = array(
            "id" => $row['id'],
            "nombre" => $row['nombre'],
            "descripcion" => $row['descripcion'],
            "nombre_talla" => $row['nombre_talla'],
            "cantidad" => $row['cantidad'],
            "nombre_categoria" => $row['nombre_categoria'],
            "precio" => $row['precio'],
            "imagen" => $imagenBase64
        );
    }
    echo json_encode($productos);
} else {
    echo json_encode(["error" => mysqli_error($conn)]);
}

mysqli_close($conn);
?>
