public class Main {
    public static void main(String[] args) {
        Libro libro1 = new Libro("Cien anos de soledad", "Gabriel Garcia Marquez");
        Libro libro2 = new Libro("El Principito", "Antoine de Saint-Exupery");

        System.out.println("=== Inventario inicial ===");
        System.out.println(libro1);
        System.out.println(libro2);

        System.out.println("\n=== Prestamo ===");
        libro1.prestar();
        libro1.prestar();

        System.out.println("\n=== Inventario actual ===");
        System.out.println(libro1);
        System.out.println(libro2);

        System.out.println("\n=== Devolucion ===");
        libro1.devolver();
        System.out.println(libro1);
    }
}
