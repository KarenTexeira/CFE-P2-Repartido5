public class Ejercicio7 {
    public static void main(String[]args){

        Cuenta cuenta1= new Cuenta (23467,"Karen Texeira");
        cuenta1.depositar (230000);
        cuenta1.retirar (60000);

        System.out.println("Numero: " + cuenta1.getNumero());
        System.out.println("Titular: " + cuenta1.getTitular());
        System.out.println("Saldo: " + cuenta1.getSaldo());

    }
}
class Cuenta{
    private int numero;
    private String titular;
    private double saldo;

    public Cuenta (int numero, String titular) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = 0;
    }

    public void depositar (double monto){
        saldo=saldo + monto;
        }
    public void retirar (double monto){
        if (monto<= saldo){
                saldo=saldo - monto;
        }else{
            System.out.println("El retiro supera el saldo");
        }

    }
    public double getSaldo() {
            return saldo;
        }
    public String getTitular() {
            return titular;
        }
    public int getNumero(){
            return numero;
        }
    }
