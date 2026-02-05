public class Main {
    public static void main(String[] args) {

        Estudiante estudiante1 = new Estudiante("Juan Pérez", 20, "Ingeniería");
        Estudiante estudiante2 = new Estudiante("María López", 22, "Administración");

        estudiante1.mostrarInformacion();
        System.out.println("----------------");
        estudiante2.mostrarInformacion();
    }
}

