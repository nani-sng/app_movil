<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Sistema de Login</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>

<h1>Bienvenido</h1>

<div class="botones">
    <button onclick="mostrarFormulario('usuario')">Login Usuario</button>
    <button onclick="mostrarFormulario('admin')">Login Admin</button>
    <button onclick="mostrarFormulario('registro')">Registro Usuario</button>
</div>

<div id="formularios">
    <div id="formUsuario" class="form oculto">
        <h2>Login Usuario</h2>
        <form action="login_user.php" method="POST">
            <input type="text" name="usuario" placeholder="Usuario" required>
            <input type="password" name="pass" placeholder="Contraseña" required>
            <button type="submit">Entrar</button>
        </form>
    </div>

    <div id="formAdmin" class="form oculto">
        <h2>Login Admin</h2>
        <form action="login_admin.php" method="POST">
            <input type="text" name="usuario" placeholder="Usuario" required>
            <input type="password" name="pass" placeholder="Contraseña" required>
            <button type="submit">Entrar</button>
        </form>
    </div>

    <div id="formRegistro" class="form oculto">
        <h2>Registro Usuario</h2>
        <form action="NewUser.php" method="POST">
            <input type="text" name="nombre" placeholder="Nombre" required>
            <input type="text" name="apellidos" placeholder="Apellidos" required>
            <input type="text" name="telefono" placeholder="Teléfono" required>
            <input type="text" name="usuario" placeholder="Usuario" required>
            <input type="password" name="pass" placeholder="Contraseña" required>
            <button type="submit">Registrar</button>
        </form>
    </div>
</div>

<script>
function mostrarFormulario(tipo) {
    document.querySelectorAll('.form').forEach(f => f.classList.add('oculto'));
    if (tipo === 'usuario') document.getElementById('formUsuario').classList.remove('oculto');
    if (tipo === 'admin') document.getElementById('formAdmin').classList.remove('oculto');
    if (tipo === 'registro') document.getElementById('formRegistro').classList.remove('oculto');
}
</script>

</body>
</html>
