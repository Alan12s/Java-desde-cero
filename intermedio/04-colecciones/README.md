# Colecciones en Java

## Índice
1. [¿Qué son las Colecciones?](#qué-son-las-colecciones)
2. [List](#list)
3. [Set](#set)
4. [Map](#map)
5. [Queue](#queue)
6. [Iterar Colecciones](#iterar-colecciones)
7. [Ejemplos Prácticos](#ejemplos-prácticos)
8. [Ejercicios](#ejercicios)

---

## ¿Qué son las Colecciones?

Las **colecciones** son estructuras de datos que permiten almacenar múltiples elementos. Java proporciona un framework completo en el paquete `java.util`.

```
┌─────────────────────────────────────────────────────┐
│              COLECCIONES                           │
├─────────────────────────────────────────────────────┤
│                                                     │
│  List     → ArrayList, LinkedList                  │
│  Set      → HashSet, TreeSet                     │
│  Map      → HashMap, TreeMap                     │
│  Queue    → LinkedList, PriorityQueue           │
│                                                     │
└─────────────────────────────────────────────────────┘
```

---

## List

Una **Lista** es una colección ordenada que permite elementos duplicados.

### ArrayList

```java
import java.util.ArrayList;
import java.util.List;

public class ArrayListEjemplo {
    
    public static void main(String[] args) {
        
        // ========================================
        // CREAR UNA LISTA
        // ========================================
        
        List<String> nombres = new ArrayList<>();
        
        // ========================================
        // AGREGAR ELEMENTOS
        // ========================================
        
        nombres.add("Juan");           // Agregar al final
        nombres.add("María");
        nombres.add("Pedro");
        
        nombres.add(0, "Ana");         // Agregar en índice específico
        
        // ========================================
        // TAMAÑO
        // ========================================
        
        System.out.println("Tamaño: " + nombres.size());
        
        // ========================================
        // ACCEDER ELEMENTOS
        // ========================================
        
        String primer = nombres.get(0);
        System.out.println("Primer elemento: " + primer);
        
        // ========================================
        // MODIFICAR
        // ========================================
        
        nombres.set(0, "Ana María");  // Cambiar elemento
        
        // ========================================
        // ELIMINAR
        // ========================================
        
        nombres.remove(0);           // Por índice
        nombres.remove("Pedro");     // Por valor
        
        // ========================================
        // RECORRER
        // ========================================
        
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
        
        // ========================================
        // CONTIENE
        // ========================================
        
        boolean tiene = nombres.contains("Juan");
        System.out.println("Contiene Juan: " + tiene);
        
        // ========================================
        // BUSCAR ÍNDICE
        // ========================================
        
        int indice = nombres.indexOf("María");
        System.out.println("Índice de María: " + indice);
    }
}
```

### LinkedList

```java
import java.util.LinkedList;
import java.util.List;

public class LinkedListEjemplo {
    
    public static void main(String[] args) {
        
        LinkedList<String> cola = new LinkedList<>();
        
        // addFirst, addLast
        cola.addFirst("Primero");
        cola.addLast("Último");
        
        // getFirst, getLast
        System.out.println(cola.getFirst());
        System.out.println(cola.getLast());
        
        // removeFirst, removeLast
        cola.removeFirst();
        cola.removeLast();
    }
}
```

---

## Set

Un **Set** es una colección sin elementos duplicados.

### HashSet

```java
import java.util.HashSet;
import java.util.Set;

public class HashSetEjemplo {
    
    public static void main(String[] args) {
        
        Set<String> nombres = new HashSet<>();
        
        // Agregar elementos
        nombres.add("Juan");
        nombres.add("María");
        nombres.add("Juan");  // No se agrega (duplicado)
        
        System.out.println("Tamaño: " + nombres.size());  // 2
        
        // contains
        System.out.println("Contiene Juan: " + nombres.contains("Juan"));
        
        // remove
        nombres.remove("Juan");
        
        // Iterar
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
    }
}
```

### TreeSet

```java
import java.util.TreeSet;

public class TreeSetEjemplo {
    
    public static void main(String[] args) {
        
        TreeSet<Integer> numeros = new TreeSet<>();
        
        numeros.add(5);
        numeros.add(2);
        numeros.add(8);
        numeros.add(1);
        
        // Ya ordenado automáticamente
        for (int n : numeros) {
            System.out.println(n);  // 1, 2, 5, 8
        }
        
        // Métodos especiales de TreeSet
        System.out.println("Primer elemento: " + numeros.first());
        System.out.println("Último elemento: " + numeros.last());
        System.out.println("Menores a 5: " + numeros.lower(5));
        System.out.println("Mayores a 5: " + numeros.higher(5));
    }
}
```

---

## Map

Un **Map** stores pares clave-valor.

### HashMap

```java
import java.util.HashMap;
import java.util.Map;

public class HashMapEjemplo {
    
    public static void main(String[] args) {
        
        // ========================================
        // CREAR MAP
        // ========================================
        
        Map<String, Integer> personas = new HashMap<>();
        
        // ========================================
        // AGREGAR ELEMENTOS
        // ========================================
        
        personas.put("Juan", 25);
        personas.put("María", 30);
        personas.put("Pedro", 28);
        
        // ========================================
        // OBTENER VALOR
        // ========================================
        
        int edad = personas.get("Juan");
        System.out.println("Juan tiene " + edad + " años");
        
        // ========================================
        // CONTIENE CLAVE
        // ========================================
        
        boolean tiene = personas.containsKey("María");
        System.out.println("Contiene María: " + tiene);
        
        // ========================================
        // ELIMINAR
        // ========================================
        
        personas.remove("Pedro");
        
        // ========================================
        // TAMANO
        // ========================================
        
        System.out.println("Tamaño: " + personas.size());
        
        // ========================================
        // ITERAR
        // ========================================
        
        // Por claves
        for (String clave : personas.keySet()) {
            System.out.println("Clave: " + clave);
        }
        
        // Por valores
        for (Integer valor : personas.values()) {
            System.out.println("Valor: " + valor);
        }
        
        // Por entradas
        for (Map.Entry<String, Integer> entrada : personas.entrySet()) {
            System.out.println(entrada.getKey() + " = " + entrada.getValue());
        }
    }
}
```

### TreeMap

```java
import java.util.TreeMap;

public class TreeMapEjemplo {
    
    public static void main(String[] args) {
        
        TreeMap<String, String> capitales = new TreeMap<>();
        
        capitales.put("España", "Madrid");
        capitales.put("Francia", "París");
        capitales.put("Italia", "Roma");
        
        // Ya ordenado por clave
        for (String pais : capitales.keySet()) {
            System.out.println(pais + ": " + capitales.get(pais));
        }
        
        // Métodos especiales
        System.out.println("Primera clave: " + capitales.firstKey());
        System.out.println("Última clave: " + capitales.lastKey());
    }
}
```

---

## Queue

Una **Cola** sigue el orden FIFO (First In, First Out).

```java
import java.util.LinkedList;
import java.util.Queue;

public class QueueEjemplo {
    
    public static void main(String[] args) {
        
        Queue<String> cola = new LinkedList<>();
        
        // Agregar (al final)
        cola.add("Cliente1");
        cola.add("Cliente2");
        cola.add("Cliente3");
        
        // Ver primero (sin remover)
        System.out.println("Primero: " + cola.peek());
        
        // Remover y obtener
        System.out.println("Atendiendo: " + cola.poll());
        System.out.println("Siguiente: " + cola.poll());
        
        System.out.println("Quedan: " + cola.size());
    }
}
```

---

## Iterar Colecciones

### Iterator

```java
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Iteradores {
    
    public static void main(String[] args) {
        
        List<String> nombres = new ArrayList<>();
        nombres.add("Juan");
        nombres.add("María");
        nombres.add("Pedro");
        
        // ========================================
        // FOR EACH
        // ========================================
        
        for (String nombre : nombres) {
            System.out.println(nombre);
        }
        
        // ========================================
        // ITERATOR
        // ========================================
        
        Iterator<String> it = nombres.iterator();
        
        while (it.hasNext()) {
            String nombre = it.next();
            System.out.println(nombre);
            
            // Eliminar mientras itera
            if (nombre.equals("María")) {
                it.remove();
            }
        }
        
        // ========================================
        // forEach (Java 8+)
        // ========================================
        
        nombres.forEach(n -> System.out.println(n));
        
        // ========================================
        // MÉTODO REFERENCIA
        // ========================================
        
        nombres.forEach(System.out::println);
    }
}
```

---

## Ejemplos Prácticos

### Ejemplo 1: Lista de productos

```java
import java.util.ArrayList;
import java.util.List;

public class ListaProductos {
    
    public static void main(String[] args) {
        
        List<String> productos = new ArrayList<>();
        
        productos.add("Laptop");
        productos.add("Teléfono");
        productos.add("Tablet");
        productos.add("Laptop");  // Duplicado permitido en List
        
        // Buscar
        if (productos.contains("Laptop")) {
            System.out.println("Laptop encontrado");
        }
        
        // Contar
        int contador = 0;
        for (String p : productos) {
            if (p.equals("Laptop")) {
                contador++;
            }
        }
        System.out.println("Cantidad de Laptops: " + contador);
    }
}
```

### Ejemplo 2: Conjunto sin duplicados

```java
import java.util.HashSet;
import java.util.Set;

public class SinDuplicados {
    
    public static void main(String[] args) {
        
        Set<Integer> numeros = new HashSet<>();
        
        numeros.add(1);
        numeros.add(2);
        numeros.add(1);  // No se agrega
        
        System.out.println("Tamaño: " + numeros.size());  // 2
        
        // Eliminar duplicados de una lista
        List<Integer> listaConDup = new ArrayList<>();
        listaConDup.add(1);
        listaConDup.add(2);
        listaConDup.add(1);
        listaConDup.add(3);
        
        Set<Integer> sinDup = new HashSet<>(listaConDup);
        System.out.println("Sin duplicados: " + sinDup);
    }
}
```

### Ejemplo 3: Diccionario

```java
import java.util.HashMap;
import java.util.Map;

public class Diccionario {
    
    public static void main(String[] args) {
        
        Map<String, String> traducciones = new HashMap<>();
        
        traducciones.put("hello", "hola");
        traducciones.put("world", "mundo");
        traducciones.put("java", "java");
        
        // Traducir
        String palabra = "java";
        String traduccion = traducciones.get(palabra);
        System.out.println(palabra + " = " + traduccion);
        
        // Todas las traducciones
        for (Map.Entry<String, String> entry : traducciones.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}
```

---

## Ejercicios

### Ejercicio 1: Gestor de contactos
Usa un Map para almacenar contactos (nombre → teléfono).

### Ejercicio 2: Lista de tareas
Usa una List para manage una lista de tareas.

### Ejercicio 3: Conjunto único
Usa un Set para eliminar duplicados de una lista.

### Ejercicio 4: Inventario
Usa un Map para gestionar inventario de productos.

### Ejercicio 5: Cola de impresión
Usa una Queue para simular una cola de impresión.

---

## Resumen

- **List**: Ordered, duplicate allowed → ArrayList, LinkedList
- **Set**: Unordered, no duplicates → HashSet, TreeSet (ordenado)
- **Map**: Clave-valor → HashMap, TreeMap (ordenado)
- **Queue**: FIFO → LinkedList, PriorityQueue

---

## Siguiente Tema

En el siguiente tema aprenderás sobre **[Archivos](../05-archivos/README.md)**.