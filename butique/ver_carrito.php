<?php
header('Content-Type: application/json; charset=utf-8');
include("conexion.php");

$id_usuario = isset($_GET['id_usuario']) ? intval($_GET['id_usuario']) : 0;
if ($id_usuario <= 0) {
    echo json_encode([]);
    exit;
}

// Consulta para traer datos completos del carrito
$sql = "SELECT c.id AS id_carrito, p.id AS id_producto, p.nombre, p.descripcion,
        c.cantidad AS cantidad_carrito, t.nombre AS nombre_talla, 
        cat.nombre AS nombre_categoria, p.precio, p.imagen
        FROM carrito c
        INNER JOIN productos p ON c.id_producto = p.id
        INNER JOIN tallas t ON p.id_talla = t.id
        INNER JOIN categorias cat ON p.id_categoria = cat.id
        WHERE c.id_usuario = ?";

$stmt = $conn->prepare($sql);
$stmt->bind_param("i", $id_usuario);
$stmt->execute();
$res = $stmt->get_result();

$lista = [];
while ($row = $res->fetch_assoc()) {
    $imagenBase64 = "";
    if (!empty($row['imagen']) && file_exists("../imagenes/".$row['imagen'])) {
        $imagenBase64 = base64_encode(file_get_contents("../imagenes/".$row['imagen']));
    }

    $lista[] = [
        'id_carrito' => $row['id_carrito'],
        'id_producto' => $row['id_producto'],
        'nombre' => $row['nombre'],
        'descripcion' => $row['descripcion'],
        'cantidad_carrito' => $row['cantidad_carrito'],
        'nombre_talla' => $row['nombre_talla'],
        'nombre_categoria' => $row['nombre_categoria'],
        'precio' => $row['precio'],
        'imagen' => $imagenBase64
    ];
}

echo json_encode($lista);
$conn->close();
?>
