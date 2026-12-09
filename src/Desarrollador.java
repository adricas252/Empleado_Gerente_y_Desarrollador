public class Desarrollador  extends Empleado {
    private String lenguajeProgramacion;

    public Desarrollador(String nombre, double salario, String departamento, String lenguajeProgramacion) {
        super(nombre, salario, departamento);
        if (lenguajeProgramacion == null || lenguajeProgramacion.trim().isEmpty()) {
            throw new IllegalArgumentException("El lenguaje de programación no puede ser nulo ni estar vacío.");
        }
        this.lenguajeProgramacion = lenguajeProgramacion.trim();
    }

    public String getLenguajeProgramacion() {
        return lenguajeProgramacion;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("  [Desarrollador] Lenguaje: " + lenguajeProgramacion);
    }
}
