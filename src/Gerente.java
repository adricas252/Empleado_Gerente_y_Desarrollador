public class Gerente  extends Empleado {
    private double bono;

    public Gerente(String nombre, double salario, String departamento, double bono) {
        super(nombre, salario, departamento);
        if (bono < 0) {
            throw new IllegalArgumentException("El bono no puede ser negativo");
        }
        this.bono = bono;
    }

    public double getBono() {
        return bono;
    }

    public double calcularSalarioTotal() {
        return getSalario() + bono;
    }

    @Override
    public void mostrarInformacion() {
        super.mostrarInformacion();
        System.out.println("Bono: " + bono + ", Salario total: " + calcularSalarioTotal());
    }
}
