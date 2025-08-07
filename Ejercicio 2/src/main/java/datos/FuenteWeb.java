package src.main.java.datos;
import java.util.ArrayList;
import java.util.List;

import src.main.java.modelo.Documento;
public class FuenteWeb implements FuenteDatos {
    @Override
    public List<Documento> obtenerDocumentos() {
        System.out.println("Crawling documentos desde la web...");
        
        List<Documento> documentos = new ArrayList<>();
        documentos.add(new Documento("Home Page", "Bienvenido a nuestro sitio web", "www.ejemplo.com"));
        documentos.add(new Documento("Blog", "Artículos interesantes", "blog.ejemplo.com"));
        
        return documentos;
    }
}