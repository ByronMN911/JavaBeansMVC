<!--
Autor: Byron Melo
Fecha: 2025/11/25
Versión: 1.0
Descripción:
Esta página JSP muestra variables enviadas desde el servlet controlador.
Se despliegan valores almacenados en el alcance request y sesión,
incluyendo un objeto 'rectangulo' con sus propiedades (base, altura y área).
-->
<!DOCTYPE html>
<html>
<head>
    <!-- Configura la codificación de caracteres -->
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

    <!-- Título de la pestaña -->
    <title>Despliegue de Variables</title>
</head>

<body>
<!-- Título principal de la página -->
<h1>Despliegue de Variables</h1>

<!-- Muestra una variable disponible en el alcance request -->
Variable en alcance request: ${mensaje}
<br/><br/>

<!-- Sección donde se despliegan variables almacenadas en la sesión -->
Variable en alcance sesion:
<br/>

<!-- Se muestra un objeto 'rectangulo' con sus atributos -->
Rectangulo:
<br/>
Base: ${rectangulo.base}
<br/>
Altura: ${rectangulo.altura}
<br/>
Area: ${rectangulo.area}
<br/><br/>

<!-- Enlace para regresar a la página principal -->
<a href="${pageContext.request.contextPath}/index.jsp">Regresar al inicio</
