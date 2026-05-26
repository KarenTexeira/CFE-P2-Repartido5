public class Ejercicio9 {
    public static void main(String[]args){
        Producto producto1= new Producto(1,"Gelatina", 20, 56.7);

        producto1.vender(10);
        producto1.reponer(20);

        System.out.println("Stock actual: " + producto1.getStock());
        System.out.println("Precio: " + producto1.getPrecio());
    }
}

class Producto{
    private int codigo;
    private String nombre;
    private int stock;
    private double precio;

    public Producto(int codigo, String nombre, int stock, double precio){
        this.nombre=nombre;
        this.codigo=codigo;

        if(stock>=0) {
            this.stock = stock;
        }else{
            System.out.println("Stock negativo");
        }
        if (precio>0) {
            this.precio = precio;
        }else {
            System.out.println("El precio es negativo");
        }
        }
    public void vender(int cantidad) {
        if (cantidad <= stock) {
            stock = stock - cantidad;
        } else {
            System.out.println("No hay stock suficiente");
        }
    }
    public void reponer(int cantidad){
                stock=stock + cantidad;
            }
    public int getStock(){
                return stock;
            }
    public double getPrecio() {
                return precio;
            }
    public void setPrecio(double nuevoPrecio){
            if(nuevoPrecio>0) {
                this.precio = nuevoPrecio;
            }else{
                System.out.println("Precio invalido");



        }

    }

}
