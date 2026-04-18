import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;

public class Ejercicio24ContarLineas {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("salida.txt"));
            int lineas = 0;
            while (br.readLine() != null) {
                lineas++;
            }
            br.close();
            System.out.println("Total lineas: " + lineas);
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}