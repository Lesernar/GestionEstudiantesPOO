/**
 * Clase derivada de Estudiante.
 * Representa a un estudiante de posgrado.
 */
public class estudianteposgrado extends estudiante {

    private String lineaInvestigacion;

    public estudianteposgrado(String nombre,
                              String matricula,
                              String carrera,
                              String lineaInvestigacion) {

        super(nombre, matricula, carrera);

        this.lineaInvestigacion = lineaInvestigacion;
    }

    /**
     * Sobrescribe el método heredado.
     */
    @Override
    public void mostrarInformacion() {

        super.mostrarInformacion();

        System.out.println("Línea de investigación: "
                + lineaInvestigacion);

    }

    /**
     * Método exclusivo.
     */
    public void publicarArticulo() {

        System.out.println(nombre + " publicó un artículo científico.");

    }

}
