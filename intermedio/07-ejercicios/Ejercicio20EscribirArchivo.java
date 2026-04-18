import java.io.FileWriter;
import java.io.IOException;

public class Ejercicio20EscribirArchivo {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("salida.txt");
            fw.write("Hola mundo");
            fw.close();
            System.out.println("Archivo escrito");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}