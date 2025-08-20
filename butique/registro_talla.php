<?php
header('Content-Type: text/plain; charset=utf-8');
ini_set('display_errors', 1);
error_reporting(E_ALL);

include 'conexion.php';

function tallaExiste($conn, $nombre_talla) {
    $sql = "SELECT COUNT(*) as total FROM tallas WHERE nombre_talla LIKE ?";
    $stmt = $conn->prepare($sql);
    if (!$stmt) {
        echo "Error en la consulta: " . $conn->error;
        exit;
    }
    $likeNombre = "%".$nombre_talla."%";
    $stmt->bind_param("s", $likeNombre);
    $stmt->execute();
    $result = $stmt->get_result();
    $row = $result->fetch_assoc();
    $stmt->close();

    return $row['total'] > 0;
}

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    if (isset($_POST['nombre_talla']) && !empty(trim($_POST['nombre_talla']))) {
        $nombre_talla = trim($_POST['nombre_talla']);

        if (tallaExiste($conn, $nombre_talla)) {
            // No usar http_response_code(409);
            echo "La talla ya existe";
            exit;
        }

        $sql = "INSERT INTO tallas (nombre_talla) VALUES (?)";
        $stmt = $conn->prepare($sql);

        if (!$stmt) {
            echo "Error en la consulta: " . $conn->error;
            exit;
        }

        $stmt->bind_param("s", $nombre_talla);

        if ($stmt->execute()) {
            echo "Talla registrada correctamente";
        } else {
            echo "Error al registrar la talla";
        }

        $stmt->close();
    } else {
        echo "Falta el nombre de la talla";
    }
} else {
    echo "Método no permitido";
}

$conn->close();
?>
