class Trabajador extends User {
    Trabajador(String nombre, String apellido, String usuario, String contrasena, String zona) {
        super(nombre, apellido, usuario, contrasena, "Trabajador", zona);
    }
}