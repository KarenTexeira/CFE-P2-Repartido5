public class Ejercicio6 {
    public static void main(String[] args) {

        Libro libro1= new Libro("La voz de tu alma", "lain Garcia Calvo",2013);
        System.out.println(libro1.getTitulo());
        System.out.println(libro1.getAutor());
        System.out.println(libro1.getAnio());
    }
}

class Libro{
    private String titulo;
    private String autor;
    private int anio;

    public Libro(String titulo, String autor, int anio) {
        this.titulo = titulo;
        this.autor = autor;

        if (anio <= 2026) {
            this.anio = anio;
        } else {
            System.out.println("El año no puede ser mayor al actual");
        }
    }
    public String getTitulo() {
            return titulo;
        }
    public String getAutor() {
            return autor;
        }
    public int getAnio() {
            return anio;
        }
    public void setTitulo(String titulo){
            this.titulo = titulo;
        }

    public void setAutor(String autor){
                this.autor = autor;
            }
    public void setAnio(int anio){
            this.anio = anio;
        }
            }


