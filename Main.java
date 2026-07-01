public class Main {

    public static void main(String[] args) {

        estudiante estudiante1 = new estudiante(
                "Ana López",
                "A001",
                "Ingeniería en Sistemas"
        );

        estudiante estudiante2 = new estudiante(
                "Carlos Pérez",
                "A002",
                "Administración"
        );

        estudiante1.mostrarInformacion();

        System.out.println("--------------------------");

        estudiante2.mostrarInformacion();

        System.out.println("--------------------------");

        estudiante2.cambiarCarrera("Contabilidad");

        System.out.println("Después del cambio:");

        estudiante2.mostrarInformacion();
    }
}