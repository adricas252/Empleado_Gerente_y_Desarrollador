public class TestEmpleado {

    public static void main(String[] args) {
        Gerente gerente = new Gerente("Marta", 2300, "Operaciones", 800.0);
        Desarrollador desarrollador = new Desarrollador("David", 3400, "Desarrollo", "Java");

        gerente.mostrarInformacion();
        System.out.println();
        desarrollador.mostrarInformacion();
    }
}
