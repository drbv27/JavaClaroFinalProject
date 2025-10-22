import java.io.*; // Para manejo de archivos (IOException, FileReader, FileWriter, etc.)
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona la lista de contactos, incluyendo la carga y guardado en archivo.
 */
public class GestorContactos {
    private List<Contacto> listaContactos;
    private final String nombreArchivo = "contactos.txt"; // Nombre del archivo de persistencia

    /**
     * Constructor. Inicializa la lista y carga los contactos desde el archivo.
     */
    public GestorContactos() {
        this.listaContactos = new ArrayList<>();
        cargarDesdeArchivo();
    }

    /**
     * Añade un nuevo contacto a la lista en memoria.
     * @param contacto El objeto Contacto a añadir.
     */
    public void agregarContacto(Contacto contacto) {
        this.listaContactos.add(contacto);
    }

    /**
     * Devuelve la lista completa de contactos.
     * @return Una referencia a la lista de contactos.
     */
    public List<Contacto> getContactos() {
        return this.listaContactos;
    }

    /**
     * Elimina un contacto de la lista basado en su índice (posición en la lista).
     * @param indice El índice (base 0) del contacto a eliminar.
     * @return true si el contacto fue eliminado, false si el índice era inválido.
     */
    public boolean eliminarContacto(int indice) {
        if (indice >= 0 && indice < listaContactos.size()) {
            listaContactos.remove(indice);
            return true;
        }
        return false;
    }

    /**
     * Busca contactos cuyo nombre contenga el término de búsqueda (ignorando mayúsculas/minúsculas).
     * @param nombreBusqueda El texto a buscar en los nombres.
     * @return Una nueva lista conteniendo solo los contactos que coinciden.
     */
    public List<Contacto> buscarContactos(String nombreBusqueda) {
        List<Contacto> coincidencias = new ArrayList<>();
        String busquedaLower = nombreBusqueda.toLowerCase();

        for (Contacto contacto : listaContactos) {
            if (contacto.getNombre().toLowerCase().contains(busquedaLower)) {
                coincidencias.add(contacto);
            }
        }
        return coincidencias;
    }

    /**
     * Guarda la lista actual de contactos en el archivo de texto.
     * Cada contacto se guarda en una línea, con campos separados por ";".
     */
    public void guardarEnArchivo() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
            for (Contacto contacto : listaContactos) {
                // Formato: nombre;telefono;email
                String linea = String.join(";",
                        contacto.getNombre(),
                        contacto.getTelefono(),
                        contacto.getEmail());
                writer.write(linea);
                writer.newLine(); // Siguiente contacto en la siguiente línea
            }
            // Mensaje opcional de éxito
            // System.out.println("Contactos guardados en " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("ERROR CRÍTICO: No se pudo guardar los contactos en el archivo. " + e.getMessage());
        }
    }

    /**
     * Carga los contactos desde el archivo de texto al iniciar la aplicación.
     * Lee el archivo línea por línea, parsea los datos y crea objetos Contacto.
     */
    public void cargarDesdeArchivo() {
        File archivo = new File(nombreArchivo);
        // Si el archivo no existe, no hay nada que cargar.
        if (!archivo.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(";");
                // Asegurarse de que la línea tiene el formato correcto
                if (partes.length == 3) {
                    Contacto contacto = new Contacto(partes[0], partes[1], partes[2]);
                    listaContactos.add(contacto);
                }
            }
            // Mensaje opcional de éxito
            // System.out.println("Contactos cargados desde " + nombreArchivo);
        } catch (IOException e) {
            System.err.println("ERROR: No se pudo cargar los contactos desde el archivo. " + e.getMessage());
        }
    }
}