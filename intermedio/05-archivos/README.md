# Archivos en Java

## Índice
1. [¿Qué son los Archivos?](#qué-son-los-archivos)
2. [Clase File](#clase-file)
3. [Leer Archivos de Texto](#leer-archivos-de-texto)
4. [Escribir Archivos de Texto](#escribir-archivos-de-texto)
5. [Scanner para Archivos](#scanner-para-archivos)
6. [Flujos de Bytes](#flujos-de-bytes)
7. [Ejemplos Prácticos](#ejemplos-prácticos)
8. [Ejercicios](#ejercicios)

---

## ¿Qué son los Archivos?

Los **archivos** permiten persistir datos entre ejecuciones del programa. Java proporciona clases en `java.io` para leer y escribir archivos.

```
┌─────────────────────────────────────────────────────┐
│               ARCHIVOS                             │
├─────────────────────────────────────────────────────┤
│                                                     │
│  CLASE FILE: Representar archivos/directorios    │
│                                                     │
│  FLUJOS DE TEXTO:                                   │
│    - FileReader/FileWriter                        │
│    - BufferedReader/BufferedWriter              │
│                                                     │
│  FLUJOS DE BYTES:                                  │
│    - FileInputStream/FileOutputStream           │
│    - BufferedInputStream/BufferedOutputStream │
│                                                     │
│  SCANNER: Leer de archivos                       │
│                                                     │
└─────────────────────────────────────────────────────┘
```

---

## Clase File

La clase `File` representa un archivo o directorio.

```java
import java.io.File;

public class ClaseFile {
    
    public static void main(String[] args) {
        
        // ========================================
        // CREAR OBJETO FILE
        // ========================================
        
        File archivo = new File("datos.txt");
        File directorio = new File("carpeta");
        File ruta = new File("/home/usuario/documentos/archivo.txt");
        
        // ========================================
        // VERIFICAR PROPIEDADES
        // ========================================
        
        System.out.println("Existe: " + archivo.exists());
        System.out.println("Es archivo: " + archivo.isFile());
        System.out.println("Es directorio: " + archivo.isDirectory());
        System.out.println("Nombre: " + archivo.getName());
        System.out.println("Ruta: " + archivo.getPath());
        System.out.println("Ruta absoluta: " + archivo.getAbsolutePath());
        System.out.println("Tamaño: " + archivo.length() + " bytes");
        
        // ========================================
        // CREAR ARCHIVO/DIRECTORIO
        // ========================================
        
        File nuevoArchivo = new File("nuevo.txt");
        try {
            boolean creado = nuevoArchivo.createNewFile();
            System.out.println("Archivo creado: " + creado);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        File nuevaCarpeta = new File("micarpeta");
        if (!nuevaCarpeta.exists()) {
            nuevaCarpeta.mkdir();
            System.out.println("Directorio creado");
        }
        
        // ========================================
        // ELIMINAR
        // ========================================
        
        // archivo.delete();
        // directorio.delete();
        
        // ========================================
        // LISTAR CONTENIDO
        // ========================================
        
        File dir = new File(".");
        String[] archivos = dir.list();
        
        for (String nombre : archivos) {
            System.out.println(nombre);
        }
    }
}
```

---

## Leer Archivos de Texto

### FileReader básico

```java
import java.io.FileReader;
import java.io.IOException;

public class LeerArchivo {
    
    public static void main(String[] args) {
        
        FileReader reader = null;
        
        try {
            reader = new FileReader("archivo.txt");
            
            int caracter;
            while ((caracter = reader.read()) != -1) {
                System.out.print((char) caracter);
            }
        } catch (IOException e) {
            System.out.println("Error al leer: " + e.getMessage());
        } finally {
            if (reader != null) {
                try {
                    reader.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
}
```

### BufferedReader (más eficiente)

```java
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LeerConBuffered {
    
    public static void main(String[] args) {
        
        try (BufferedReader reader = new BufferedReader(
                new FileReader("archivo.txt"))) {
            
            String linea;
            while ((linea = reader.readLine()) != null) {
                System.out.println(linea);
            }
            
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### try-with-resources (automáticamente cierra)

```java
import java.io.BufferedReader;
import java.io.FileReader;

public class TryWithResources {
    
    public static void main(String[] args) {
        
        // El recurso se cierra automáticamente
        try (BufferedReader reader = new BufferedReader(
                new FileReader("archivo.txt"))) {
            
            String linea;
            int numeroLinea = 1;
            
            while ((linea = reader.readLine()) != null) {
                System.out.println(numeroLinea + ": " + linea);
                numeroLinea++;
            }
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

---

## Escribir Archivos de Texto

### FileWriter

```java
import java.io.FileWriter;
import java.io.IOException;

public class EscribirArchivo {
    
    public static void main(String[] args) {
        
        try (FileWriter writer = new FileWriter("salida.txt")) {
            
            writer.write("Primera línea\n");
            writer.write("Segunda línea\n");
            writer.write("Tercera línea");
            
            System.out.println("Archivo escrito correctamente");
            
        } catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### BufferedWriter (más eficiente)

```java
import java.io.BufferedWriter;
import java.io.FileWriter;

public class EscribirConBuffered {
    
    public static void main(String[] args) {
        
        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("salida.txt"))) {
            
            writer.write("Línea 1");
            writer.newLine();
            writer.write("Línea 2");
            writer.newLine();
            writer.write("Línea 3");
            
            System.out.println("Escritura completada");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### Escribir sin sobrescribir (append)

```java
import java.io.FileWriter;

public class EscribirAppend {
    
    public static void main(String[] args) {
        
        // true = agregar al final (no sobrescribir)
        try (FileWriter writer = new FileWriter("log.txt", true)) {
            
            writer.write("Primera ejecución\n");
            
            System.out.println("Agregado al archivo");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

---

## Scanner para Archivos

```java
import java.io.File;
import java.util.Scanner;

public class ScannerArchivo {
    
    public static void main(String[] args) throws Exception {
        
        // Leer archivo con Scanner
        Scanner scanner = new Scanner(new File("datos.txt"));
        
        while (scanner.hasNextLine()) {
            String linea = scanner.nextLine();
            System.out.println(linea);
        }
        
        scanner.close();
        
        System.out.println("\n=== LEER POR TIPOS ===");
        
        // Crear archivo de ejemplo
        try (FileWriter fw = new FileWriter("numeros.txt")) {
            fw.write("10\n20\n30\n40");
        }
        
        // Leer números
        Scanner sc = new Scanner(new File("numeros.txt"));
        
        int suma = 0;
        while (sc.hasNextInt()) {
            int num = sc.nextInt();
            suma += num;
            System.out.println("Número: " + num);
        }
        
        System.out.println("Suma: " + suma);
        
        sc.close();
    }
}
```

---

## Flujos de Bytes

### FileInputStream (leer bytes)

```java
import java.io.FileInputStream;
import java.io.IOException;

public class LeerBytes {
    
    public static void main(String[] args) {
        
        try (FileInputStream fis = new FileInputStream("imagen.jpg")) {
            
            int byteLeido;
            while ((byteLeido = fis.read()) != -1) {
                // Procesar cada byte
                System.out.print(".");
            }
            System.out.println("\nLectura completada");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### FileOutputStream (escribir bytes)

```java
import java.io.FileOutputStream;

public class EscribirBytes {
    
    public static void main(String[] args) {
        
        try (FileOutputStream fos = new FileOutputStream("copia.jpg")) {
            
            byte[] datos = {1, 2, 3, 4, 5};
            fos.write(datos);
            
            System.out.println("Bytes escritos");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Copiar archivo

```java
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;

public class CopiarArchivo {
    
    public static void main(String[] args) {
        
        try (BufferedReader reader = new BufferedReader(
                new FileReader("original.txt"));
             BufferedWriter writer = new BufferedWriter(
                new FileWriter("copia.txt"))) {
            
            String linea;
            while ((linea = reader.readLine()) != null) {
                writer.write(linea);
                writer.newLine();
            }
            
            System.out.println("Archivo copiado");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### Ejemplo 2: Contar líneas y palabras

```java
import java.io.BufferedReader;
import java.io.FileReader;

public class ContarLineas {
    
    public static void main(String[] args) {
        
        try (BufferedReader reader = new BufferedReader(
                new FileReader("documento.txt"))) {
            
            int lineas = 0;
            int palabras = 0;
            int caracteres = 0;
            String linea;
            
            while ((linea = reader.readLine()) != null) {
                lineas++;
                palabras += linea.split("\\s+").length;
                caracteres += linea.length();
            }
            
            System.out.println("Líneas: " + lineas);
            System.out.println("Palabras: " + palabras);
            System.out.println("Caracteres: " + caracteres);
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

### Ejemplo 3: Guardar configuración

```java
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.util.Properties;

public class GuardarConfig {
    
    public static void main(String[] args) {
        
        Properties config = new Properties();
        
        config.setProperty("servidor", "localhost");
        config.setProperty("puerto", "8080");
        config.setProperty("usuario", "admin");
        
        try (FileWriter writer = new FileWriter("config.properties")) {
            config.store(writer, "Configuración de la aplicación");
            System.out.println("Configuración guardada");
            
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```

---

## Ejercicios

### Ejercicio 1: Leer y mostrar archivo
Lee un archivo de texto y muestra su contenido.

### Ejercicio 2: Copiar archivo
Copia el contenido de un archivo a otro.

### Ejercicio 3: Contar palabras
Cuenta palabras, líneas y caracteres.

### Ejercicio 4: Registrar en log
Crea un sistema de 로그 que guarde fechas.

### Ejercicio 5: Agenda persistence
Guarda y carga contactos desde archivo.

---

## Resumen

- **File**: Representar archivos/directorios
- **FileReader/FileWriter**: Flujos de texto
- **BufferedReader/BufferedWriter**: Más eficiente
- **Scanner**: Leer archivos fácilmente
- **try-with-resources**: Cerrar automáticamente

---

## Siguiente Tema

En el siguiente tema aprenderás **[ Proyecto Mediano: Biblioteca ](../08-proyecto-mediano/README.md)**.