package modelo;

/*
Autor: Byron Melo
Fecha: 2025/11/25
Versión: 1.0
Descripción:
Esta clase representa un modelo JavaBean llamado Rectangulo.
Contiene dos propiedades: base y altura, así como sus métodos de acceso
(getters y setters). Además, incluye un metodo de negocio que calcula el área.
Es utilizada dentro del patrón MVC como parte de la capa "Modelo".
 */

public class Rectangulo {

    // Atributos privados del JavaBean que representan las dimensiones del rectángulo
    private int base;
    private int altura;

    // Constructor vacío (requerido para que el servlet o JSP pueda instanciarlo fácilmente)
    // Permite que el framework o librerías puedan utilizar reflexión sin parámetros
    public Rectangulo() {
    }

    // Constructor que inicializa base y altura desde la creación del objeto
    public Rectangulo(int base, int altura) {
        this.base = base;
        this.altura = altura;
    }

    // Getter para la base
    // Permite obtener el valor actual de la propiedad "base"
    public int getBase() {
        return base;
    }

    // Setter para la base
    // Permite modificar el valor de la propiedad "base"
    public void setBase(int base) {
        this.base = base;
    }

    // Getter para la altura
    public int getAltura() {
        return altura;
    }

    // Setter para la altura
    public void setAltura(int altura) {
        this.altura = altura;
    }

    // Método de negocio que calcula el área del rectángulo
    // Se retorna como double para mayor precisión si se cambia la fórmula a futuro
    public double getArea() {
        double area = this.base * this.altura;
        return area;
    }

}
