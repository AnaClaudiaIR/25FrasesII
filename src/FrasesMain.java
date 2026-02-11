import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FrasesMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String frase;
        String archivo = "frases.txt";
        List<String> lista = new ArrayList<>();

        do { //Recibir las frases por consola y guardarlas en un list
            System.out.println("Frase --> 'salir' para salir: ");
            frase = sc.nextLine();
            lista.add(frase);
        } while (!frase.equalsIgnoreCase("salir"));

        lista.removeLast(); //quitar la palabra salir

        Escribir.escribir(archivo, lista);
        Leer.leer(archivo);
        sc.close();
    }
}
