/**
 * Representa un contacto con nombre, teléfono y email.
 * Es una clase POJO (Plain Old Java Object) simple.
 */
public class Contacto {
    private String nombre;
    private String telefono;
    private String email;

    /**
     * Constructor para crear un nuevo contacto.
     * @param nombre Nombre del contacto.
     * @param telefono Teléfono del contacto.
     * @param email Email del contacto.
     */
    public Contacto(String nombre, String telefono, String email) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
    }

    // Getters para acceder a los atributos privados
    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEmail() {
        return email;
    }

    /**
     * Devuelve una representación en String del objeto Contacto.
     * Útil para imprimir la información del contacto fácilmente.
     */
    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Teléfono: " + telefono + ", Email: " + email;
    }
}