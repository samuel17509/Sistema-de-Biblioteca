import java.util.Scanner;

public class Book {

    private int matematicas = 6;
    private int sociales = 0;
    private int ciencias = 4;
    private int fisica = 1;

    protected String buscarLibro;

    // Con este metodo se le pregunta al usuario que libro esta buscando
    public void preguntarLibro() {
        Scanner pregunta = new Scanner(System.in);

        System.out.println("¿Que libro estas buscando?:  ");
        buscarLibro = pregunta.nextLine();

        if (buscarLibro.equals("sociales")) {
            System.out.println("Libro no disponible");

        } else if (buscarLibro.equals("matematicas")) {
            System.out.println("Libro disponible");

        } else if (buscarLibro.equals("ciencias")) {
            System.out.println("Libro disponible");

        } else if (buscarLibro.equals("fisica")) {
            System.out.println("Libro disponible");

        } else {
            System.out.println("Este libro no se encuentra registrado");
        }
    }

    // Con este metodo se muestra la cantidad de libros disponibles
    public void cantidadLibros() {

        if (buscarLibro.equals("sociales")) {
            System.out.println("Hay " + sociales + " libros de sociales");

        } else if (buscarLibro.equals("matematicas")) {
            System.out.println("Hay " + matematicas + " libros de matematicas");

        } else if (buscarLibro.equals("ciencias")) {
            System.out.println("Hay " + ciencias + " libros de ciencias");

        } else if (buscarLibro.equals("fisica")) {
            System.out.println("Hay " + fisica + " libros de fisica");

        } else {
            System.out.println("No reconocible");
        }
    }

    // Con este metodo se reduce la cantidad de libros disponibles luego del prestamos (Se verifica si es posible realizar el prestamos)
    public boolean prestarLibro() {

        if (buscarLibro.equals("matematicas") && matematicas > 0) {
            matematicas--;
            return true;

        } else if (buscarLibro.equals("ciencias") && ciencias > 0) {
            ciencias--;
            return true;

        } else if (buscarLibro.equals("fisica") && fisica > 0) {
            fisica--;
            return true;

        } else {
            return false;
        }
    }
}