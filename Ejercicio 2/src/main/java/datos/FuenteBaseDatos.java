package src.main.java.datos;
import java.util.ArrayList;
import java.util.List;

import src.main.java.modelo.Documento;
public class FuenteBaseDatos implements FuenteDatos {
    @Override
    public List<Documento> obtenerDocumentos() {
        System.out.println("Extrayendo documentos desde base de datos...");
        
        List<Documento> documentos = new ArrayList<>();
        documentos.add(new Documento("Registro clientes", "Datos de clientes 2023", "DB_Clientes"));
        documentos.add(new Documento("Tabla productos", "Catálogo completo de productos", "DB_Productos"));
        
        return documentos;
    }
}