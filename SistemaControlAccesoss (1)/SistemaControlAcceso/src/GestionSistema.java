import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import com.mongodb.client.model.Filters;
import com.mongodb.client.model.Updates;
import org.bson.Document;
import java.util.ArrayList;

public class GestionSistema {
    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static MongoClient mongoClient;
    private static MongoDatabase database;
    private static MongoCollection<Document> coleccionUsuarios;

    static {
        try {
            mongoClient = MongoClients.create(CONNECTION_STRING);
            database = mongoClient.getDatabase("POO202651");
            coleccionUsuarios = database.getCollection("DATOS_EXAMENCONJUNTA");

            // Si la colección está vacía, crea al admin por primera vez
            if (coleccionUsuarios.countDocuments() == 0) {
                Document adminInicial = new Document("id", 1)
                    .append("nombre", "Jordy Gabriel")
                    .append("apellido", "Admin")
                    .append("usuario", "admin")
                    .append("contrasena", "12340")
                    .append("rol", "Administrador")
                    .append("zona", "Ninguna");
                coleccionUsuarios.insertOne(adminInicial);
            }
        } catch (Exception e) {
            System.out.println("Error al conectar a Mongo: " + e.getMessage());
        }
    }

    // --- C: CREATE ---
    static void agregarTrabajador(User nuevoUsuario) {
        long totalDocs = coleccionUsuarios.countDocuments();
        int nuevoId = (int) totalDocs + 1;
        Document docEmpleado = new Document("id", nuevoId)
            .append("nombre", nuevoUsuario.nombre)
            .append("apellido", nuevoUsuario.apellido)
            .append("usuario", nuevoUsuario.usuario)
            .append("contrasena", nuevoUsuario.contrasena)
            .append("rol", nuevoUsuario.rol)
            .append("zona", nuevoUsuario.zona);
        coleccionUsuarios.insertOne(docEmpleado);
    }

    // --- R: READ (Para el Dashboard del Trabajador) ---
    static ArrayList<User> obtenerTrabajadoresPorZona(String zona) {
        ArrayList<User> lista = new ArrayList<>();
        for (Document doc : coleccionUsuarios.find(Filters.eq("zona", zona))) {
            lista.add(new Trabajador(
                doc.getString("nombre"),
                doc.getString("apellido"),
                doc.getString("usuario"),
                doc.getString("contrasena"),
                doc.getString("zona")
            ));
        }
        return lista;
    }

    // --- R: READ TODOS (Para llenar la tabla en FrmCRUDAdmin) ---
    static ArrayList<Document> obtenerTodosLosUsuarios() {
        ArrayList<Document> lista = new ArrayList<>();
        for (Document doc : coleccionUsuarios.find()) {
            lista.add(doc);
        }
        return lista;
    }

    // --- U: UPDATE ---
    static void modificarTrabajador(int id, String nom, String ape, String usr, String pass, String zona) {
        coleccionUsuarios.updateOne(
            Filters.eq("id", id),
            Updates.combine(
                Updates.set("nombre", nom),
                Updates.set("apellido", ape),
                Updates.set("usuario", usr),
                Updates.set("contrasena", pass),
                Updates.set("zona", zona)
            )
        );
    }

    // --- D: DELETE ---
    static void eliminarTrabajador(int id) {
        coleccionUsuarios.deleteOne(Filters.eq("id", id));
    }

    // Validación de Login (Solo para Admin)
    static boolean esAdminValido(String usr, String pass) {
        Document doc = coleccionUsuarios.find(Filters.and(
            Filters.eq("usuario", usr),
            Filters.eq("contrasena", pass),
            Filters.eq("rol", "Administrador")
        )).first();
        return doc != null;
    }
}