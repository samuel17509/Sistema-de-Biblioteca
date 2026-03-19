public class Lend extends Book {

    // Con este metodo se realiza el prestamo del libro
    public void realizarPrestamo(User user, Book libro) {

        System.out.println("Procesando prestamo para: " + user.getuser());

        boolean prestado = libro.prestarLibro();

        if (prestado) {
            System.out.println("Prestamo realizado con exito");

        } else {
            System.out.println("No se pudo realizar el prestamo (sin stock)");
        }
    }
}