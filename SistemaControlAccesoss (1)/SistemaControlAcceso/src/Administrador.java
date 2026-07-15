class Administrador extends User {
    Administrador(String nombre, String apellido, String usuario, String contrasena) {
        super(nombre, apellido, usuario, contrasena, "Administrador", "Ninguna");
    }
}