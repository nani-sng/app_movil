<?php
session_start();
if (!isset($_SESSION['id_usuario'])) {
    header("Location: index.php");
    exit();
}

include("conexion.php");

// Consulta para obtener productos
$sql = "SELECT id, nombre, descripcion, nombre_talla, cantidad, nombre_categoria, precio, imagen FROM productos";
$result = mysqli_query($conn, $sql);

?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Productos</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background: #f9f9f9;
            padding: 20px;
        }
        .producto {
            border: 1px solid #ccc;
            padding: 15px;
            margin: 10px;
            display: inline-block;
            width: 250px;
            background: white;
            text-align: center;
        }
        img {
            max-width: 100%;
            height: 150px;
            object-fit: cover;
        }
    </style>
</head>
<body>

<h1>Bienvenido, <?php echo $_SESSION['nombre_usuario']; ?></h1>
<h2>Lista de Productos</h2>

<div>
<?php
if ($result && mysqli_num_rows($result) > 0) {
    while ($row = mysqli_fetch_assoc($result)) {
        $imagenBase64 = "";
        if (!empty($row['imagen']) && file_exists($row['imagen'])) {
            $imagenData = file_get_contents($row['imagen']);
            $imagenBase64 = 'data:image/jpeg;base64,' . base64_encode($imagenData);
        }
        echo "<div class='producto'>";
        if ($imagenBase64) {
            echo "<img src='$imagenBase64' alt='Producto'>";
        } else {
            echo "<img src='sin_imagen.png' alt='Sin imagen'>";
        }
        echo "<h3>{$row['nombre']}</h3>";
        echo "<p>{$row['descripcion']}</p>";
        echo "<p><b>Talla:</b> {$row['nombre_talla']}</p>";
        echo "<p><b>Cantidad:</b> {$row['cantidad']}</p>";
        echo "<p><b>Categoría:</b> {$row['nombre_categoria']}</p>";
        echo "<p><b>Precio:</b> $" . number_format($row['precio'], 2) . "</p>";
        echo "</div>";
    }
} else {
    echo "<p>No hay productos disponibles</p>";
}
?>
</div>

</body>
</html>
