/**
 * Clase principal.
 * Aquí se crean objetos de las subclases para demostrar la herencia.
 */
public class Main {

    public static void main(String[] args) {

        estudiantelicenciatura alumno1 =
                new estudiantelicenciatura(
                        "Ana López",
                        "A001",
                        "Ingeniería en Sistemas",
                        6);

        estudianteposgrado alumno2 =
                new estudianteposgrado(
                        "Carlos Pérez",
                        "P001",
                        "Ciencias Computacionales",
                        "Inteligencia Artificial");

        System.out.println("===== Estudiante de Licenciatura =====");

        alumno1.mostrarInformacion();

        alumno1.realizarServicioSocial();

        System.out.println();

        System.out.println("===== Estudiante de Posgrado =====");

        alumno2.mostrarInformacion();

        alumno2.publicarArticulo();

    }

}