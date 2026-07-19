/**
 * Clase base que representa a un estudiante.
 * Contiene los atributos y métodos comunes.
 */
public class estudiante {

    protected String nombre;
    protected String matricula;
    protected String carrera;

    /**
     * Constructor de la clase base.
     */
    public estudiante(String nombre, String matricula, String carrera) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.carrera = carrera;
    }

    /**
     * Muestra la información general del estudiante.
     */
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Carrera: " + carrera);
    }
}