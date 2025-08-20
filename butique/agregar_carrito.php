<?php
header('Content-Type: application/json; charset=utf-8');
include("conexion.php");

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $id_usuario = intval($_POST['id_usuario']);
    $id_producto = intval($_POST['id_producto']);
    $cantidad = intval($_POST['cantidad']);

    // Validar stock actual
    $sqlStock = "SELECT cantidad FROM productos WHERE id = ?";
    $stmtStock = $conn->prepare($sqlStock);
    $stmtStock->bind_param("i", $id_producto);
    $stmtStock->execute();
    $resultStock = $stmtStock->get_result();

    if ($resultStock->num_rows === 0) {
        echo json_encode(["estado" => "error", "mensaje" => "Producto no encontrado"]);
        exit;
    }

    $row = $resultStock->fetch_assoc();
    $stockActual = intval($row['cantidad']);

    if ($cantidad > $stockActual) {
        echo json_encode(["estado" => "error", "mensaje" => "Cantidad mayor al stock disponible"]);
        exit;
    }

    // Insertar o actualizar cantidad en carrito
    $sqlCheck = "SELECT cantidad FROM carrito WHERE id_usuario = ? AND id_producto = ?";
    $stmtCheck = $conn->prepare($sqlCheck);
    $stmtCheck->bind_param("ii", $id_usuario, $id_producto);
    $stmtCheck->execute();
    $resultCheck = $stmtCheck->get_result();

    if ($resultCheck->num_rows > 0) {
        $rowCheck = $resultCheck->fetch_assoc();
        $nuevaCantidad = intval($rowCheck['cantidad']) + $cantidad;
        $sqlUpdate = "UPDATE carrito SET cantidad = ? WHERE id_usuario = ? AND id_producto = ?";
        $stmtUpdate = $conn->prepare($sqlUpdate);
        $stmtUpdate->bind_param("iii", $nuevaCantidad, $id_usuario, $id_producto);
        $stmtUpdate->execute();
    } else {
        $sqlInsert = "INSERT INTO carrito (id_usuario, id_producto, cantidad) VALUES (?, ?, ?)";
        $stmtInsert = $conn->prepare($sqlInsert);
        $stmtInsert->bind_param("iii", $id_usuario, $id_producto, $cantidad);
        $stmtInsert->execute();
    }

    // Actualizar stock productos
    $nuevoStock = $stockActual - $cantidad;
    $sqlStockUpdate = "UPDATE productos SET cantidad = ? WHERE id = ?";
    $stmtStockUpdate = $conn->prepare($sqlStockUpdate);
    $stmtStockUpdate->bind_param("ii", $nuevoStock, $id_producto);
    $stmtStockUpdate->execute();

    echo json_encode(["estado" => "ok", "mensaje" => "Producto agregado al carrito"]);
} else {
    echo json_encode(["estado" => "error", "mensaje" => "Método no permitido"]);
}
?>
