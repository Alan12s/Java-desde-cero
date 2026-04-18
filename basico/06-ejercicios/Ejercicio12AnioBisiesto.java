public class Ejercicio12AnioBisiesto {
    public static void main(String[] args) {
        int anio = 2024;
        
        boolean esBisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
        System.out.println(anio + " es bisiesto: " + esBisiesto);
        
        anio = 2023;
        esBisiesto = (anio % 4 == 0 && anio % 100 != 0) || (anio % 400 == 0);
        System.out.println(anio + " es bisiesto: " + esBisiesto);
    }
}