-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 19-08-2025 a las 17:22:46
-- Versión del servidor: 10.4.32-MariaDB
-- Versión de PHP: 8.0.30

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `butique`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `administradores`
--

CREATE TABLE `administradores` (
  `id` int(11) NOT NULL,
  `usuario` varchar(50) NOT NULL,
  `pass` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `administradores`
--

INSERT INTO `administradores` (`id`, `usuario`, `pass`) VALUES
(1, 'xime', '1234\r\n'),
(2, 'ais', '124\r\n');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `carrito`
--

CREATE TABLE `carrito` (
  `id` int(11) NOT NULL,
  `id_usuario` int(11) DEFAULT NULL,
  `id_producto` int(11) DEFAULT NULL,
  `cantidad` int(11) DEFAULT NULL,
  `nombre` varchar(100) DEFAULT NULL,
  `descripcion` text DEFAULT NULL,
  `nombre_talla` varchar(50) DEFAULT NULL,
  `nombre_categoria` varchar(50) DEFAULT NULL,
  `precio` decimal(10,2) DEFAULT NULL,
  `imagen` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `carrito`
--

INSERT INTO `carrito` (`id`, `id_usuario`, `id_producto`, `cantidad`, `nombre`, `descripcion`, `nombre_talla`, `nombre_categoria`, `precio`, `imagen`) VALUES
(4, 22, 18, 2, 'Falda blanca', 'Falda tableada', 'M', 'FALDAS', 80.00, 'imagenes/688c3ed7db545.jpg'),
(11, 22, 21, 2, 'Zapatillas gucci', 'tacon de 8 cm', '24', 'ZAPATILLAS', 570.00, 'imagenes/68a3eab7b84a5.jpg'),
(12, 22, 22, 4, 'coach', 'unica \ncon medidas de 10 cm largo y 10 de alto', 'ACCESORIO', 'BOLSOS', 740.00, 'imagenes/68a3f3e441681.jpg'),
(13, 22, 19, 2, 'Moño Selena.', 'Moño escolar color rojo', 'ACCESORIO', 'MOÑOS', 15.00, 'imagenes/68a3f3822f80d.jpg'),
(14, 22, 20, 2, 'Bolso Donato', 'De mano y con moño', 'ACCESORIO', 'BOLSOS', 986.00, 'imagenes/68a3ead1c7424.jpg');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `categorias`
--

CREATE TABLE `categorias` (
  `id_categoria` int(11) NOT NULL,
  `nombre_categoria` varchar(50) NOT NULL,
  `imagen` mediumtext NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `categorias`
--

INSERT INTO `categorias` (`id_categoria`, `nombre_categoria`, `imagen`) VALUES
(21, 'ZAPATILLAS', 'cat_68a25eee6dd5b.jpg'),
(22, 'VESTIDOS', 'cat_688c2f0d5ec83.jpg'),
(23, 'FALDAS', 'cat_68a25f1731ae4.jpg'),
(24, 'CONJUNTOS', 'cat_68a25f5690856.jpg'),
(25, 'SUETERES.', 'cat_688c2f6a280ea.jpg'),
(26, 'MOÑOS', 'cat_68a25f8d95766.jpg'),
(27, 'BLUSAS', 'cat_68a2618b2493d.jpg'),
(28, 'BOLSOS', 'cat_68a25ff84aa3f.jpg'),
(29, 'LENTES', 'cat_68a261780c78b.jpg');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `productos`
--

CREATE TABLE `productos` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `descripcion` text NOT NULL,
  `nombre_talla` varchar(50) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `nombre_categoria` varchar(50) NOT NULL,
  `precio` int(11) NOT NULL,
  `imagen` mediumtext NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `productos`
--

INSERT INTO `productos` (`id`, `nombre`, `descripcion`, `nombre_talla`, `cantidad`, `nombre_categoria`, `precio`, `imagen`) VALUES
(17, 'Zapatillas Sara', 'Tacon grueso y comodo', '23', 21, 'CONJUNTOS', 550, 'imagenes/68a3ea48ebce9.jpg'),
(18, 'Falda Luisa Q.', 'Falda tableada', 'M', 150, 'FALDAS', 80, 'imagenes/68a3ea74d0172.jpg'),
(19, 'Moño Selena.', 'Moño escolar color rojo', 'ACCESORIO', 150, 'MOÑOS', 15, 'imagenes/68a3f3822f80d.jpg'),
(20, 'Bolso Donato', 'De mano y con moño', 'ACCESORIO', 20, 'BOLSOS', 986, 'imagenes/68a3ead1c7424.jpg'),
(21, 'Zapatillas gucci', 'tacon de 8 cm', '24', 15, 'ZAPATILLAS', 570, 'imagenes/68a3eab7b84a5.jpg'),
(22, 'coach', 'unica \ncon medidas de 10 cm largo y 10 de alto', 'ACCESORIO', 74, 'BOLSOS', 740, 'imagenes/68a3f3e441681.jpg');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tallas`
--

CREATE TABLE `tallas` (
  `id_talla` int(11) NOT NULL,
  `nombre_talla` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `tallas`
--

INSERT INTO `tallas` (`id_talla`, `nombre_talla`) VALUES
(2, 'S'),
(3, 'M'),
(4, 'L'),
(5, 'XL'),
(6, 'XXL'),
(27, 'UNITALLA'),
(28, 'XS'),
(36, 'ACCESORIO'),
(37, '23'),
(38, '22'),
(39, '24'),
(40, '25');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `id` int(11) NOT NULL,
  `nombre` varchar(100) NOT NULL,
  `apellidos` varchar(100) NOT NULL,
  `telefono` varchar(20) NOT NULL,
  `usuario` varchar(50) NOT NULL,
  `pass` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id`, `nombre`, `apellidos`, `telefono`, `usuario`, `pass`) VALUES
(1, 'Ana', 'González', 'ana.gonzalez@example', 'anaG', 'passAna01'),
(2, 'Luis', 'Ramírez', 'luis.ramirez@example', 'luisR', 'luisPass02'),
(3, 'María', 'Fernández', 'maria.fernandez@exam', 'mariaF', 'maria03'),
(4, 'ais', 'ramirez', '3154', 'ais', '123'),
(5, 'Sofía', 'López', 'sofia.lopez@example.', 'sofiaL', 'sofia05'),
(6, 'Jorge', 'Martínez', 'jorge.martinez@examp', 'jorgeM', 'jorge06'),
(7, 'Lucía', 'Pérez', 'lucia.perez@example.', 'luciaP', 'luciaPass07'),
(8, 'Miguel', 'Torres', 'miguel.torres@exampl', 'miguelT', 'miguel08'),
(9, 'Elena', 'Ruiz', 'elena.ruiz@example.c', 'elenaR', 'elena09'),
(10, 'Pedro', 'Flores', 'pedro.flores@example', 'pedroF', 'pedro10'),
(11, 'Valeria', 'Gómez', 'valeria.gomez@exampl', 'valeriaG', 'valeria11'),
(12, 'Ricardo', 'Vargas', 'ricardo.vargas@examp', 'ricardoV', 'ricardo12'),
(13, 'Camila', 'Díaz', 'camila.diaz@example.', 'camilaD', 'camila13'),
(14, 'Andrés', 'Castillo', 'andres.castillo@exam', 'andresC', 'andres14'),
(15, 'Isabel', 'Mendoza', 'isabel.mendoza@examp', 'isabelM', 'isabel15'),
(16, 'Fernando', 'Ramírez', 'fernando.ramirez@exa', 'fernandoR', 'fernan16'),
(17, 'Paula', 'Ortega', 'paula.ortega@example', 'paulaO', 'paula17'),
(18, 'Diego', 'Herrera', 'diego.herrera@exampl', 'diegoH', 'diego18'),
(19, 'Natalia', 'Vega', 'natalia.vega@example', 'nataliaV', 'natalia19'),
(20, 'Sergio', 'Molina', 'sergio.molina@exampl', 'sergioM', 'sergio20'),
(21, 'Carlos', 'Sánchez', 'carlos.sanchez@examp', 'carlosS', 'carlitos04'),
(22, 'h', 'h', '4645', 's', 's'),
(23, 'mari', 'salome', '36848484', 'mari3', '778');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `ventas`
--

CREATE TABLE `ventas` (
  `id` int(11) NOT NULL,
  `id_usuario` int(11) NOT NULL,
  `fecha` datetime NOT NULL DEFAULT current_timestamp(),
  `total` decimal(10,2) NOT NULL DEFAULT 0.00
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `administradores`
--
ALTER TABLE `administradores`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `usuario` (`usuario`);

--
-- Indices de la tabla `carrito`
--
ALTER TABLE `carrito`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `categorias`
--
ALTER TABLE `categorias`
  ADD PRIMARY KEY (`id_categoria`);

--
-- Indices de la tabla `productos`
--
ALTER TABLE `productos`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `tallas`
--
ALTER TABLE `tallas`
  ADD PRIMARY KEY (`id_talla`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `usuario` (`usuario`);

--
-- Indices de la tabla `ventas`
--
ALTER TABLE `ventas`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_usuario` (`id_usuario`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `administradores`
--
ALTER TABLE `administradores`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT de la tabla `carrito`
--
ALTER TABLE `carrito`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT de la tabla `categorias`
--
ALTER TABLE `categorias`
  MODIFY `id_categoria` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=30;

--
-- AUTO_INCREMENT de la tabla `productos`
--
ALTER TABLE `productos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

--
-- AUTO_INCREMENT de la tabla `tallas`
--
ALTER TABLE `tallas`
  MODIFY `id_talla` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=41;

--
-- AUTO_INCREMENT de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=24;

--
-- AUTO_INCREMENT de la tabla `ventas`
--
ALTER TABLE `ventas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `ventas`
--
ALTER TABLE `ventas`
  ADD CONSTRAINT `ventas_ibfk_1` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
