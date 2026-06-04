package automovilismo;

public class Piloto {

    private String nombre;
    private int edad;
    private double salario;
    private String premios;
    private Monoplaza monoplaza ;

    public Piloto(String nombre, int edad, double salario, String premios, Monoplaza monoplaza) {
        this.nombre = nombre;
        this.edad = edad;
        this.salario = salario;
        this.premios = premios;
        this.monoplaza = monoplaza;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }

    public String getPremios() {
        return premios;
    }

    public void setPremios(String premios) {
        this.premios = premios;
    }

    public Monoplaza getMonoplaza() {
        return monoplaza;
    }

    public void setMonoplaza(Monoplaza monoplaza) {
        this.monoplaza = monoplaza;
    }

    @Override
    public String toString() {
        return "Piloto{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", salario=" + salario +
                ", premios='" + premios + '\'' +
                ", monoplaza=" + monoplaza +
                '}';
    }
}
