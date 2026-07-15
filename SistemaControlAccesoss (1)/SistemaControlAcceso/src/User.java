abstract class User {
    static int contadorId = 1;
    int id;
    String nombre;
    String apellido;
    String usuario;
    String contrasena;
    String rol;
    String zona;

    User(String nombre, String apellido, String usuario, String contrasena, String rol, String zona) {
        this.id = contadorId++;
        this.nombre = nombre;
        this.apellido = apellido;
        this.usuario = usuario;
        this.contrasena = contrasena;
        this.rol = rol;
        this.zona = zona;
    }
}