package src.main.java.salida;
import java.util.List;
import src.main.java.modelo.Documento;

public class SalidaSearchUI implements Salida {
    @Override
    public void mostrar(List<Documento> documentos) {
        System.out.println("\nMostrando " + documentos.size() + " documentos en la UI de búsqueda:");
        for (Documento doc : documentos) {
            System.out.println("- " + doc.getTitulo() + " (Fuente: " + doc.getFuenteOrigen() + ")");
        }
    }
}
