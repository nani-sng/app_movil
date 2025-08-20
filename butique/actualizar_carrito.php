<?php
include("conexion.php");

if ($_SERVER['REQUEST_METHOD'] == 'POST') {
    $id_usuario = $_POST['id_usuario'];
    $id_producto = $_POST['id_producto'];
    $cantidad = intval($_POST['cantidad']);

    // Obtener datos del producto
    $sql = "SELECT p.id, p.nombre, p.descripcion, p.cantidad, 
                   t.nombre_talla, c.nombre_categoria, p.imagen, p.precio
            FROM productos p
            INNER JOIN tallas t ON p.id_talla = t.id
            INNER JOIN categorias c ON p.id_categoria = c.id
            WHERE p.id = ?";
    $stmt = $conn->prepare($sql);
    $stmt->bind_param("i", $id_producto);
    $stmt->execute();
    $result = $stmt->get_result();
    $producto = $result->fetch_assoc();

    if ($producto) {
        // Insertar en carrito
        $sqlInsert = "INSERT INTO carrito (id_usuario, id_producto, nombre, descripcion, cantidad, nombre_talla, nombre_categoria, imagen, precio)
                      VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        $stmtInsert = $conn->prepare($sqlInsert);
        $stmtInsert->bind_param("iississss", $id_usuario, $id_producto,
            $producto['nombre'], $producto['descripcion'], $cantidad,
            $producto['nombre_talla'], $producto['nombre_categoria'],
            $producto['imagen'], $producto['precio']);
        $stmtInsert->execute();
        echo "ok";
    } else {
        echo "Producto no encontrado";
    }
}
?>
