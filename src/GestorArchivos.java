import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class GestorArchivos {

    private static final String CARPETA_DATA = "data";

    private static Path obtenerRuta(String nombre) {
        String archivo = nombre.endsWith(".dat") ? nombre : nombre + ".dat";
        return Paths.get(CARPETA_DATA, archivo);
    }

    public static void guardar(String nombre, GestorAcademico gestor) throws IOException {
        Path directorio = Paths.get(CARPETA_DATA);
        if (!Files.exists(directorio)) {
            Files.createDirectories(directorio);
        }

        Path rutaArchivo = obtenerRuta(nombre);
        try (ObjectOutputStream objOut = new ObjectOutputStream(new FileOutputStream(rutaArchivo.toFile(),false))) {
            objOut.writeObject(gestor);
        }
    }

    public static GestorAcademico cargar(String nombre) throws IOException, ClassNotFoundException {
        Path rutaArchivo = obtenerRuta(nombre);
        try (ObjectInputStream objIn = new ObjectInputStream(new FileInputStream(rutaArchivo.toFile()))) {
            return (GestorAcademico) objIn.readObject();
        }
    }

    public static boolean existe(String nombre) {
        return Files.exists(obtenerRuta(nombre));
    }

    public static boolean borrar(String nombre) throws IOException {
        return Files.deleteIfExists(obtenerRuta(nombre));
    }
}