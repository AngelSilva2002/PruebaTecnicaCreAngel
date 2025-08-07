import java.util.ArrayList;
import java.util.List;

import src.main.java.busqueda.Buscador;
import src.main.java.datos.FuenteArchivo;
import src.main.java.datos.FuenteBaseDatos;
import src.main.java.datos.FuenteDatos;
import src.main.java.datos.FuenteWeb;
import src.main.java.modelo.Documento;
import src.main.java.salida.Salida;
import src.main.java.salida.SalidaDashboard;
import src.main.java.salida.SalidaSearchUI;

public class Main {
    public static void main(String[] args) {
        // Obtener documentos
        FuenteDatos archivos = new FuenteArchivo();
        FuenteDatos web = new FuenteWeb();
        FuenteDatos baseDatos = new FuenteBaseDatos();
        
        List<Documento> todosDocumentos = new ArrayList<>();
        todosDocumentos.addAll(archivos.obtenerDocumentos());
        todosDocumentos.addAll(web.obtenerDocumentos());
        todosDocumentos.addAll(baseDatos.obtenerDocumentos());
        
        // Crear salidas
        Salida salidaBusqueda = new SalidaSearchUI();
        Salida salidaDashboard = new SalidaDashboard();
        
        // Mostrar todos los documentos
        salidaBusqueda.mostrar(todosDocumentos);
        salidaDashboard.mostrar(todosDocumentos);
        
        // Buscar documentos 
        Buscador buscador = new Buscador();
        List<Documento> resultados = buscador.buscar("informe", todosDocumentos);
        
        // Mostrar resultados de búsqueda
        System.out.println("\nResultados de la búsqueda:");
        salidaBusqueda.mostrar(resultados);
    }
}