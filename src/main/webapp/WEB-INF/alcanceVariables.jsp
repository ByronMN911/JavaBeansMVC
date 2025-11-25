<!--
Autor: Byron Melo
Fecha: 2025/11/25
Versión: 1.0
Descripción:
Esta página JSP muestra cómo se comportan las variables almacenadas en
diferentes alcances (request, session y application). Se despliegan
tres objetos Rectangulo distintos según su ámbito de vida y accesibilidad.
-->
<!DOCTYPE html>
<html>
<head>
    <!-- Configuración de codificación -->
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">

    <!-- Título mostrado en la pestaña del navegador -->
    <title>Alcance de Variables</title>
</head>

<body>
<!-- Título principal -->
<h1>Alcance de Variables</h1>
<br/>

<!-- Despliegue de una variable en alcance request (dura una sola petición) -->
Variable request:
<br/>
Base: ${rectanguloRequest.base}
<br/>
Altura: ${rectanguloRequest.altura}
<br/>
Area: ${rectanguloRequest.area}

<br/><br/>

<!-- Despliegue de una variable en alcance session (dura mientras la sesión esté activa) -->
Variable session:
<br/>
Base: ${rectanguloSession.base}
<br/>
Altura: ${rectanguloSession.altura}
<br/>
Area: ${rectanguloSession.area}

<br/><br/>

<!-- Despliegue de una variable en alcance application (compartida entre todos los usuarios) -->
Variable application:
<br/>
Base: ${rectanguloApplication.base}
<br/>
Altura: ${rectanguloApplication.altura}
<br/>
Area: ${rectanguloApplication.area}

<br/><br/>

<!-- Enlace para regresar a la página principal -->
<a href="${pageContext.request.contextPath}/index.jsp">Regresar al inicio</a>

</body>
</html>
