# Introducción a Aplicaciones de Escritorio en Java

## ¿Qué opciones hay?

Java ofrece varias tecnologías para crear aplicaciones de escritorio:

### 1. JavaFX (Recomendado)

**JavaFX** es la tecnología moderna para crear aplicaciones de escritorio en Java. Es parte del JDK desde Java 8 hasta Java 10, y ahora es un módulo separado.

**Características**:
- UI moderna y atractiva
- Controles ricos
- FXML para diseñar interfaces
- Scene Builder (editor visual)
- Animaciones y efectos

**Ejemplo**:
```java
public class App extends Application {
    @Override
    public void start(Stage stage) {
        Button boton = new Button("Clic me");
        boton.setOnAction(e -> System.out.println("Clic!"));
        
        Scene escena = new Scene(new StackPane(boton), 300, 200);
        stage.setScene(escena);
        stage.show();
    }
}
```

**Dependencia Maven**:
```xml
<dependency>
    <groupId>org.openjfx</groupId>
    <artifactId>javafx-controls</artifactId>
    <version>17</version>
</dependency>
```

### 2. Swing (Legacy)

**Swing** fue la tecnología estándar para escritorio por años. Aunque obsoleto, muchas aplicaciones aún lo usan.

**Características**:
-久 bien documentado
- Muitos tutoriales disponibles
- Funciona en cualquier JDK

**Ejemplo**:
```java
public class EjemploSwing {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Mi Aplicación");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        
        JButton boton = new JButton("Clic me");
        boton.addActionListener(e -> System.out.println("Clic!"));
        frame.add(boton);
        
        frame.setVisible(true);
    }
}
```

### 3. AWT (Legacy)

El más antiguo. Apenas se usa hoy en día.

---

## Herramientas para JavaFX

### Scene Builder

**Scene Builder** es un editor visual para crear interfaces JavaFX. Arrastras componentes, generas XML (FXML).

**Descargar**: https://gluonhq.com/products/scene-builder/

### CSS para JavaFX

```css
.button {
    -fx-background-color: #007bff;
    -fx-text-fill: white;
    -fx-padding: 8px 16px;
}

.button:hover {
    -fx-background-color: #0056b3;
}
```

---

## Estructura típica JavaFX

```
src/
├── java/com/app/
│   ├── App.java              (Main)
│   ├── Controller.java      (Lógica)
│   └── MainController.java
├── resources/
│   ├── com/app/
│   │   ├── primary.fxml    (Diseño)
│   │   ├── styles.css      (Estilos)
│   │   └── app.css
```

---

## Ejemplo completo JavaFX

### App.java
```java
public class App extends Application {
    
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(
            getClass().getResource("primary.fxml")
        );
        Scene scene = new Scene(loader.load());
        
        stage.setScene(scene);
        stage.setTitle("Mi Aplicación");
        stage.show();
    }
}
```

### primary.fxml
```xml
<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.layout.GridPane?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.TextField?>

<GridPane fx:controller="com.app.Controller"
         hgap="10" vgap="10"
         xmlns:fx="http://javafx.com/fxml/1">

    <padding>
        <Insets top="20" right="20" bottom="20" left="20"/>
    </padding>

    <Label text="Nombre:"
           GridPane.columnIndex="0" GridPane.rowIndex="0"/>

    <TextField fx:id="nombreField"
              GridPane.columnIndex="1" GridPane.rowIndex="0"/>

    <Button text="Saludar"
            onAction="#saludar"
            GridPane.columnIndex="1" GridPane.rowIndex="1"/>
</GridPane>
```

### Controller.java
```java
public class Controller {
    @FXML private TextField nombreField;
    
    @FXML
    private void saludar() {
        String nombre = nombreField.getText();
        System.out.println("¡Hola " + nombre + "!");
    }
}
```

---

## Cuál elegir?

| Tecnología | Cuándo usarlo |
|------------|-------------|
| **JavaFX** | Nuevas aplicaciones de escritorio |
| **Swing** | Mantenimiento de sistemas existentes |

---

## Recursos

- JavaFX: https://openjfx.io/
- Scene Builder: https://gluonhq.com/products/scene-builder/
- Tutoriales: https://code.makery.edu/library/javafx-tutorial/