/**
 * Clase que representa un estudiante.
 */
public class estudiante{

    // Atributos
    private String nombre;
    private String matricula;
    private String carrera;

    // Constructor
    public estudiante(String nombre, String matricula, String carrera) {
        this.nombre = nombre;
        this.matricula = matricula;
        this.carrera = carrera;
    }

    // Método para mostrar la información
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Matrícula: " + matricula);
        System.out.println("Carrera: " + carrera);
    }

    // Método para cambiar la carrera
    public void cambiarCarrera(String nuevaCarrera) {
        this.carrera = nuevaCarrera;
    }
}

