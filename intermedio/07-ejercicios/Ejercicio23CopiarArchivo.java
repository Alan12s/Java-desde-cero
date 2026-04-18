import java.io.FileReader;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;

public class Ejercicio23CopiarArchivo {
    public static void main(String[] args) {
        try {
            BufferedReader br = new BufferedReader(new FileReader("salida.txt"));
            BufferedWriter bw = new BufferedWriter(new FileWriter("copia.txt"));
            
            String linea;
            while ((linea = br.readLine()) != null) {
                bw.write(linea);
                bw.newLine();
            }
            
            br.close();
            bw.close();
            System.out.println("Archivo copiado");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}