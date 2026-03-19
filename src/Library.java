import java.util.Scanner;

public class Library {
    public static void main(String[] args) {
        Scanner usr = new Scanner(System.in);

        // Objeto usuario
        User owner = new User();

        System.out.println("Cual es tu usuario?: ");
        String perfil = usr.nextLine();

        // Aqui se guarda el usuario
        owner.setuser(perfil);

        // Aqui se muestra el usuario
        System.out.println("User: " + owner.getuser());

        // Objeto libro
        Book leer = new Book();

        // Aqui preguntamos el libro que se esta buscando
        leer.preguntarLibro();

        // Esto nos muestra la cnatidad de libros disponibles segun el libro seleccionado previamente
        leer.cantidadLibros();

        // Objeto prestamo
        Lend prestamo = new Lend();

        prestamo.realizarPrestamo(owner, leer);
    }
}