/**
 * Clase derivada de Estudiante.
 * Representa a un estudiante de licenciatura.
 */
public class estudiantelicenciatura extends estudiante {

    private int semestre;

    public estudiantelicenciatura(String nombre, String matricula, String carrera, int semestre) {
        super(nombre, matricula, carrera);
        this.semestre = semestre;
    }

    /**
     * Sobrescribe el método de la clase base.
     */
    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Semestre: " + semestre);
    }

    /**
     * Método exclusivo.
     */
    public void realizarServicioSocial() {

        System.out.println(nombre + " está realizando su servicio social.");
    }

}