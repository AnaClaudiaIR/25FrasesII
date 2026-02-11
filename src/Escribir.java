import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;
import java.util.Set;

public class Escribir {
    public static void escribir(String fichero, List<String> lista) { //Método que recibe el nombre del fichero, y la lista de frases
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fichero))){
            for (String line : lista) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error de escribir --> " + e.getMessage());
        }
    }
}
