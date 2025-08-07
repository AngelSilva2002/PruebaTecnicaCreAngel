package src.main.java.salida;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import src.main.java.modelo.Documento;

public class SalidaDashboard implements Salida {
    @Override
    public void mostrar(List<Documento> documentos) {
        System.out.println("\nMostrando resumen de documentos por fuente en el Dashboard:");
        
        // Contar documentos por fuente
        Map<String, Integer> conteoFuentes = new HashMap<>();
        for (Documento doc : documentos) {
            conteoFuentes.put(doc.getFuenteOrigen(), 
                conteoFuentes.getOrDefault(doc.getFuenteOrigen(), 0) + 1);
        }
        
        // Mostrar estadísticas
        conteoFuentes.forEach((fuente, cantidad) -> 
            System.out.println(fuente + ": " + cantidad + " documentos"));
    }

}
