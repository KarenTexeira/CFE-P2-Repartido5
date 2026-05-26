public class Ejercicio8 {
    public static void main(String[]args){
        Empleado empleado1= new Empleado("Karen Texeira","Jefe",70000);
        System.out.println("Nombre: " + empleado1.getNombre());
        System.out.println("Cargo: " + empleado1.getCargo());
        System.out.println("Sueldo: " + empleado1.getSueldoFinal());

    }
}
class Empleado{
    private String nombre;
    private String cargo;
    private double sueldo;

    public Empleado(String nombre, String cargo,double sueldo) {
        this.nombre=nombre;
        this.cargo=cargo;

        if (sueldo>=0) {
            this.sueldo=sueldo;
        } else {
            System.out.println("El sueldo base es negativo");
        }
    }
    public double getSueldoFinal(){
        if(cargo.equals("Jefe")) {
            return sueldo + (sueldo * 0.20);
        }else{
            return sueldo;
        }
    }
    public String getNombre() {
            return nombre;
        }
    public String getCargo() {
            return cargo;
        }
    public double getsueldo() {
            return sueldo;
        }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }
    public void setSueldo(double sueldo) {
        this.sueldo = sueldo;
    }
}
