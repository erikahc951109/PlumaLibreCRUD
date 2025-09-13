import dao.AcrosticoDAO;
import model.Acrostico;

public class Main {
    public static void main(String[] args) {
        AcrosticoDAO dao = new AcrosticoDAO();

        // Insertar un nuevo acróstico (id_usuario=1 debe existir en la tabla usuarios)
        Acrostico nuevo = new Acrostico(1, "AMOR", "Amar mucho, Optimismo, Respeto");
        dao.insertar(nuevo);

        // Listar todos los acrósticos
        System.out.println("Lista de acrósticos:");
        for (Acrostico a : dao.listar()) {
            System.out.println(a);
        }

        // Actualizar (asegúrate que existe id=1)
        Acrostico actualizar = new Acrostico(1, "PAZ", "Paciencia, Amor, Zonas seguras");
        actualizar.setId(1);
        dao.actualizar(actualizar);

        // Eliminar (asegúrate que existe id=1)
        dao.eliminar(1);
    }
}
