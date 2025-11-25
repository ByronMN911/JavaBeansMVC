<!--
Autor: Byron Melo
Fecha: 2025/11/25
Versión: 1.0
Descripción:
Esta página JSP actúa como una vista simple dentro del patrón MVC.
Muestra un mensaje recibido desde el controlador y ofrece enlaces para
interactuar con el servlet controlador, permitiendo enviar o no parámetros
según la acción que se requiera ejecutar.
-->

<!DOCTYPE html>
<html>
<head>
    <!-- Configura la codificación del contenido -->
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

    <!-- Título de la página -->
    <title>Ejemplo MVC</title>
</head>

<body>
<!-- Encabezado principal -->
<h1>Ejemplo MVC</h1>
<br/>

<!-- Muestra un mensaje enviado desde el servlet (controlador) -->
<div style="color:red">${mensaje}</div>
<br/>

<!-- Enlace hacia el servlet controlador sin enviar parámetros -->
<a href="${pageContext.request.contextPath}/ServletControlador">
    Link al servlet controlador SIN parametros
</a>

<br/><br/>

<!-- Enlace hacia el servlet controlador enviando el parámetro 'accion' = agregarVariables -->
<a href="${pageContext.request.contextPath}/ServletControlador?accion=agregarVariables">
    Link al servlet controlador para agregar las variables
</a>

<br/><br/>

<!-- Enlace hacia el servlet controlador enviando el parámetro 'accion' = listarVariables -->
<a href="${pageContext.request.contextPath}/ServletControlador?accion=listarVariables">
    Link al servlet controlador para listar variables
</a>
</body>
</html>
