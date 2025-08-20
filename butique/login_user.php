<?php
include("conexion.php");

if ($_SERVER['REQUEST_METHOD'] === 'POST') {
    $usuario = $_POST['usuario'];
    $clave = $_POST['pass'];

    $consulta = "SELECT id, usuario FROM usuarios WHERE usuario=? AND pass=?";
    $stmt = $conn->prepare($consulta);
    $stmt->bind_param("ss", $usuario, $clave);
    $stmt->execute();
    $resultado = $stmt->get_result();

    if ($resultado->num_rows > 0) {
        $row = $resultado->fetch_assoc();
        echo json_encode([
            "estado" => "ok",
            "id_usuario" => $row['id'],
            "nombre_usuario" => $row['usuario']
        ]);
    } else {
        echo json_encode(["estado" => "error"]);
    }
} else {
    echo json_encode(["estado" => "error"]);
}
?>
