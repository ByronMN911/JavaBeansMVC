package controlador;
/*
Autor: Byron Melo
Fecha: 2025/11/25
Versión: 1.0
Descripción:
Este servlet actúa como el controlador principal dentro del patrón MVC.
Recibe solicitudes desde las vistas (JSP), procesa parámetros, crea objetos
del modelo, los asigna a diferentes alcances (request, sesión y application)
y redirige a las páginas correspondientes dependiendo de la acción solicitada.
*/

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletContext;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import modelo.Rectangulo;

/*
    @WebServlet define que esta clase es un servlet
    name = nombre interno del servlet
    urlPatterns = qué URL activa este servlet (ruta pública)
*/
@WebServlet(name = "ServletControlador", urlPatterns = {"/ServletControlador"})
public class ServletControlador extends HttpServlet {
    /*
     Las llaves { } que abren inmediatamente después de "public class ServletControlador"
     indican el INICIO del cuerpo de la clase.

     Lo que está dentro pertenece a la definición del servlet:
     - métodos
     - variables (si hubiera)
     - lógica de procesamiento

     Esta estructura es obligatoria en Java:
     Cada clase debe estar envuelta entre llaves para delimitar su alcance.

     El servlet funciona en un entorno multi-hilo:
     - El contenedor (Tomcat, GlassFish, Payara, etc.) crea UNA SOLA instancia del servlet.
     - Cada petición es atendida por un hilo distinto.
     - Por eso se define toda la lógica dentro de métodos, NO en atributos globales,
       ya que sería inseguro (condiciones de carrera).
    */

    /**
     * Metodo que procesa tanto GET como POST.
     * Se usa esta estructura para evitar duplicar código en doGet() y doPost().
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 1. Obtener el parámetro "accion" enviado desde un enlace o formulario
        String accion = request.getParameter("accion");

        // 2. Crear objetos del modelo (JavaBeans)
        // Se asignan valores de ejemplo para demostrar el alcance de variables
        Rectangulo rectanguloRequest = new Rectangulo(2, 1);
        Rectangulo rectanguloSession = new Rectangulo(3, 4);
        Rectangulo rectanguloApplication = new Rectangulo(5, 6);

        // 3. Verificar qué acción debe ejecutarse según el parámetro recibido
        if ("agregarVariables".equals(accion)) {

            // -------- ALCANCE REQUEST --------
            // La variable existe SOLO durante esta petición.
            request.setAttribute("rectanguloRequest", rectanguloRequest);

            // -------- ALCANCE SESSION --------
            // Dura mientras el usuario no cierre el navegador o no expire la sesión.
            HttpSession sesion = request.getSession();
            sesion.setAttribute("rectanguloSession", rectanguloSession);

            // -------- ALCANCE APPLICATION --------
            // Variable compartida entre TODOS los usuarios del sistema.
            ServletContext application = this.getServletContext();
            application.setAttribute("rectanguloApplication", rectanguloApplication);

            // Mensaje de confirmación para mostrar en la vista
            request.setAttribute("mensaje", "Las variables fueron agregadas");

            // Redirige nuevamente a index.jsp
            request.getRequestDispatcher("index.jsp").forward(request, response);

        } else if ("listarVariables".equals(accion)) {

            // Redirige a la página que muestra los valores almacenados
            request.getRequestDispatcher("WEB-INF/alcanceVariables.jsp").forward(request, response);

        } else {

            // Si la acción no coincide con las anteriores, se muestra un mensaje
            request.setAttribute("mensaje", "Acción no proporcionada o desconocida");

            // Retorna al inicio
            request.getRequestDispatcher("index.jsp").forward(request, response);
        }
    }

    /*
     doGet(): metodo que se ejecuta cuando la solicitud HTTP es de tipo GET
     (cuando se accede mediante un enlace o URL en el navegador)
     Delegamos el procesamiento a processRequest() para evitar duplicación.
    */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /*
     doPost(): metodo que se ejecuta cuando la solicitud HTTP es de tipo POST
     (cuando un formulario envía datos)
     También delega a processRequest().
    */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /*
     Metodo opcional que devuelve una breve descripción del servlet.
     Útil para el contenedor y mantenimiento.
    */
    @Override
    public String getServletInfo() {
        return "Controlador principal para gestión de alcances y navegación MVC";
    }

}