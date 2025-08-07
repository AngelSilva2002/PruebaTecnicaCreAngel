package src.main.java.datos;
import java.util.ArrayList;
import java.util.List;

import src.main.java.modelo.Documento;

public class  FuenteArchivo implements FuenteDatos {
    @Override
    public List<Documento> obtenerDocumentos() {
        System.out.println("Obteniendo documentos desde archivos locales...");
        
        List<Documento> documentos = new ArrayList<>();
        documentos.add(new Documento("Informe 2023", "Contenido del informe anual 2023", "Archivo1.txt"));
        documentos.add(new Documento("Manual Usuario", "Instrucciones para el usuario final", "Manual.pdf"));
        
        return documentos;
    }
}