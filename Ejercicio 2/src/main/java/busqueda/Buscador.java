package src.main.java.busqueda;
import java.util.List;

import src.main.java.modelo.Documento;

import java.util.ArrayList;

public class Buscador {

    public List<Documento> buscar(String termino, List<Documento> documentos) {
        System.out.println("\nBuscando término: '" + termino + "' en " + documentos.size() + " documentos.");
        
        // Simulación: siempre retorna los primeros 2 documentos
        int limite = Math.min(2, documentos.size());
        List<Documento> resultados = new ArrayList<>(documentos.subList(0, limite));
        
        System.out.println("Encontrados " + resultados.size() + " resultados simulados.");
        return resultados;
    }
}
