package src.main.java.salida;
import java.util.List;

import src.main.java.modelo.Documento;

public interface Salida {
    void mostrar(List<Documento> documentos);
}