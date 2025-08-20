<?php
header('Content-Type: text/plain; charset=utf-8');
include 'conexion.php';

function guardarImagen($base64) {
    $rutaCarpeta = "iconos/";
    if (!is_dir($rutaCarpeta)) {
        mkdir($rutaCarpeta, 0755, true);
    }

    $nombreArchivo = uniqid("cat_") . ".jpg";
    $rutaCompleta = $rutaCarpeta . $nombreArchivo;

    $imagenDecodificada = base64_decode($base64);
    file_put_contents($rutaCompleta, $imagenDecodificada);

    // Devuelve sólo el nombre del archivo para guardar en BD
    return $nombreArchivo;
}

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $nombre = $_POST['nombre_categoria'] ?? '';
    $imagenBase64 = $_POST['imagen'] ?? '';

    if (empty(trim($nombre))) {
        echo "Falta el nombre de la categoría";
        exit;
    }

    // Verificar si ya existe
    $check = $conn->prepare("SELECT COUNT(*) as total FROM categorias WHERE nombre_categoria = ?");
    $check->bind_param("s", $nombre);
    $check->execute();
    $res = $check->get_result()->fetch_assoc();
    if ($res['total'] > 0) {
        echo "La categoría ya existe";
        exit;
    }

    // Guardar imagen y obtener nombre archivo
    $nombreArchivo = '';
    if (!empty($imagenBase64)) {
        $nombreArchivo = guardarImagen($imagenBase64);
    }

    $sql = "INSERT INTO categorias (nombre_categoria, imagen) VALUES (?, ?)";
    $stmt = $conn->prepare($sql);
    $stmt->bind_param("ss", $nombre, $nombreArchivo);

    if ($stmt->execute()) {
        echo "Categoría registrada correctamente";
    } else {
        echo "Error al registrar la categoría: " . $conn->error;
    }

    $stmt->close();
    $conn->close();
} else {
    echo "Método no permitido";
}
?>
