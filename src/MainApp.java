import java.util.List;
import java.util.Scanner;

/**
 * Clase principal que contiene el método main y maneja la interacción con el usuario.
 */
public class MainApp {
    // Declaramos Scanner y GestorContactos como estáticos para poder usarlos
    // fácilmente desde los métodos estáticos auxiliares de esta clase.
    private static Scanner scanner = new Scanner(System.in);
    private static GestorContactos gestor = new GestorContactos();

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            System.out.print("Elige una opción: ");
            // Validar que la entrada sea un número
            while (!scanner.hasNextInt()) {
                System.out.println("Entrada inválida. Por favor, introduce un número.");
                scanner.next(); // Descartar la entrada incorrecta
                System.out.print("Elige una opción: ");
            }
            opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea pendiente después de nextInt()

            switch (opcion) {
                case 1:
                    anadirNuevoContacto();
                    break;
                case 2:
                    verTodosLosContactos();
                    break;
                case 3:
                    buscarContactoPorNombre();
                    break;
                case 4:
                    eliminarUnContacto();
                    break;
                case 0:
                    gestor.guardarEnArchivo(); // Asegurarse de guardar antes de salir
                    System.out.println("Guardando contactos y saliendo...");
                    break;
                default:
                    System.out.println("Opción no válida. Por favor, inténtalo de nuevo.");
            }
        } while (opcion != 0);

        scanner.close(); // Cerrar el Scanner al finalizar la aplicación
    }

    /**
     * Muestra el menú de opciones al usuario.
     */
    private static void mostrarMenu() {
        System.out.println("\n===== GESTOR DE CONTACTOS =====");
        System.out.println("1. Añadir nuevo contacto");
        System.out.println("2. Ver todos los contactos");
        System.out.println("3. Buscar contacto por nombre");
        System.out.println("4. Eliminar contacto");
        System.out.println("0. Guardar y Salir");
        System.out.println("==============================");
    }

    /**
     * Solicita los datos de un nuevo contacto al usuario y lo añade al gestor.
     */
    private static void anadirNuevoContacto() {
        System.out.println("\n--- Añadir Nuevo Contacto ---");
        System.out.print("Introduce el nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Introduce el teléfono: ");
        String telefono = scanner.nextLine();
        System.out.print("Introduce el email: ");
        String email = scanner.nextLine();

        // Validaciones básicas (opcional pero recomendado)
        if (nombre.trim().isEmpty() || telefono.trim().isEmpty()) {
            System.out.println("Error: El nombre y el teléfono no pueden estar vacíos.");
            return;
        }

        Contacto nuevoContacto = new Contacto(nombre, telefono, email);
        gestor.agregarContacto(nuevoContacto);
        System.out.println("¡Contacto añadido exitosamente!");
    }

    /**
     * Muestra la lista completa de contactos, numerados.
     */
    private static void verTodosLosContactos() {
        System.out.println("\n--- Lista Completa de Contactos ---");
        List<Contacto> contactos = gestor.getContactos();
        if (contactos.isEmpty()) {
            System.out.println("La lista de contactos está vacía.");
        } else {
            for (int i = 0; i < contactos.size(); i++) {
                // Se imprime el número (i+1) seguido de la info del contacto (usando toString())
                System.out.println((i + 1) + ". " + contactos.get(i));
            }
        }
    }

    /**
     * Pide un término de búsqueda y muestra los contactos coincidentes.
     */
    private static void buscarContactoPorNombre() {
        System.out.println("\n--- Buscar Contacto por Nombre ---");
        System.out.print("Introduce el nombre (o parte del nombre) a buscar: ");
        String nombreBusqueda = scanner.nextLine();
        List<Contacto> resultados = gestor.buscarContactos(nombreBusqueda);

        System.out.println("\n--- Resultados de Búsqueda ---");
        if (resultados.isEmpty()) {
            System.out.println("No se encontraron contactos que coincidan con '" + nombreBusqueda + "'.");
        } else {
            for (Contacto contacto : resultados) {
                System.out.println(contacto);
            }
        }
    }

    /**
     * Muestra la lista numerada y pide al usuario el número del contacto a eliminar.
     */
    private static void eliminarUnContacto() {
        System.out.println("\n--- Eliminar Contacto ---");
        // Primero mostramos la lista para que el usuario sepa qué número elegir
        verTodosLosContactos();
        List<Contacto> contactos = gestor.getContactos();
        if (contactos.isEmpty()) {
            return; // No hay nada que eliminar si la lista está vacía
        }

        System.out.print("Introduce el número del contacto que deseas eliminar: ");
        while (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida. Por favor, introduce un número.");
            scanner.next(); // Descartar entrada incorrecta
            System.out.print("Introduce el número del contacto a eliminar: ");
        }
        int numeroEliminar = scanner.nextInt();
        scanner.nextLine(); // Consumir salto de línea

        // Convertimos el número del usuario (base 1) al índice del ArrayList (base 0)
        boolean eliminado = gestor.eliminarContacto(numeroEliminar - 1);

        if (eliminado) {
            System.out.println("Contacto eliminado exitosamente.");
        } else {
            System.out.println("Número de contacto inválido. No se eliminó ningún contacto.");
        }
    }
}