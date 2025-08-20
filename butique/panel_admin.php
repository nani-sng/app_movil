<?php
session_start();
if (!isset($_SESSION['admin'])) {
    header("Location: index.php");
    exit();
}
?>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Panel Administrativo</title>
    <style>
        body { font-family: Arial; background: #f4f4f4; padding: 20px; }
        h1 { text-align: center; }
        nav { background: orange; padding: 10px; text-align: center; }
        nav a { margin: 0 15px; color: white; text-decoration: none; font-weight: bold; }
        section { background: white; padding: 20px; margin-top: 20px; border-radius: 5px; }
        input, select, textarea { display: block; margin: 10px 0; padding: 8px; width: 100%; }
        button { padding: 8px 12px; background: orange; color: white; border: none; cursor: pointer; }
        table { width: 100%; border-collapse: collapse; margin-top: 15px; }
        table, th, td { border: 1px solid #ccc; }
        th, td { padding: 8px; text-align: left; }
        .acciones a { margin: 0 5px; text-decoration: none; color: blue; }
    </style>
</head>
<body>

<h1>Panel Administrativo</h1>
<nav>
    <a href="#talla">Agregar Talla</a>
    <a href="#categoria">Agregar Categoría</a>
    <a href="#producto">Agregar Producto</a>
    <a href="#usuarios">Ver Usuarios</a>
    <a href="logout.php">Cerrar Sesión</a>
</nav>

<!-- Agregar Talla -->
<section id="talla">
    <h2>Agregar Talla</h2>
    <form action="agregar_talla.php" method="POST">
        <input type="text" name="nombre_talla" placeholder="Nombre de la talla" required>
        <button type="submit">Agregar</button>
    </form>
</section>

<!-- Agregar Categoría -->
<section id="categoria">
    <h2>Agregar Categoría</h2>
    <form action="agregar_categoria.php" method="POST" enctype="multipart/form-data">
        <input type="text" name="nombre_categoria" placeholder="Nombre de la categoría" required>
        <label>Icono (imagen):</label>
        <input type="file" name="imagen" accept="image/*">
        <button type="submit">Agregar</button>
    </form>
</section>

<!-- Agregar Producto -->
<section id="producto">
    <h2>Agregar Producto</h2>
    <form action="agregar_producto.php" method="POST" enctype="multipart/form-data">
        <input type="text" name="nombre" placeholder="Nombre" required>
        <textarea name="descripcion" placeholder="Descripción" required></textarea>
        <input type="text" name="nombre_talla" placeholder="Talla" required>
        <input type="number" name="cantidad" placeholder="Cantidad" required>
        <input type="text" name="nombre_categoria" placeholder="Categoría" required>
        <input type="number" step="0.01" name="precio" placeholder="Precio" required>
        <label>Imagen:</label>
        <input type="file" name="imagen" accept="image/*">
        <button type="submit">Agregar</button>
    </form>
</section>

<!-- Ver Usuarios -->
<section id="usuarios">
    <h2>Usuarios Registrados</h2>
    <?php
    include("conexion.php");
    $usuarios = $conn->query("SELECT * FROM usuarios");
    if ($usuarios->num_rows > 0) {
        echo "<table>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Apellidos</th>
                    <th>Teléfono</th>
                    <th>Usuario</th>
                    <th>Contraseña</th>
                    <th>Acciones</th>
                </tr>";
        while ($row = $usuarios->fetch_assoc()) {
            echo "<tr>
                    <td>{$row['id']}</td>
                    <td>{$row['nombre']}</td>
                    <td>{$row['apellidos']}</td>
                    <td>{$row['telefono']}</td>
                    <td>{$row['usuario']}</td>
                    <td>{$row['pass']}</td>
                    <td class='acciones'>
                        <a href='editar_usuario.php?id={$row['id']}'>Editar</a> |
                        <a href='eliminar_usuario.php?id={$row['id']}'>Eliminar</a>
                    </td>
                </tr>";
        }
        echo "</table>";
    } else {
        echo "<p>No hay usuarios registrados.</p>";
    }
    ?>
</section>

</body>
</html>
