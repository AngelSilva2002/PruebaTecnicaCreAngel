package src.main.java.datos;
import java.util.List;

import src.main.java.modelo.Documento;

public interface FuenteDatos {
    List<Documento> obtenerDocumentos();
}