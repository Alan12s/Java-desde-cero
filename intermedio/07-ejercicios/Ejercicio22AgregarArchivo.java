import java.io.FileWriter;
import java.io.IOException;

public class Ejercicio22AgregarArchivo {
    public static void main(String[] args) {
        try {
            FileWriter fw = new FileWriter("salida.txt", true);
            fw.write("\nNueva linea");
            fw.close();
            System.out.println("Archivo agregado");
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}