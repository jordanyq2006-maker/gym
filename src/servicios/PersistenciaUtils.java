package servicios;

import java.io.*;
import java.util.List;

public class PersistenciaUtils {

    public static void guardar(String archivo, List<?>... listas) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(archivo))) {
            oos.writeObject(listas);
        }
    }

    public static Object[] cargar(String archivo) throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            return (Object[]) ois.readObject();
        }
    }
}