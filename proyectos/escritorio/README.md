# Proyecto Escritorio: Aplicación con JavaFX

## Descripción

Aplicación de escritorio completa usando JavaFX.

## Tecnologías

- Java 17+
- JavaFX 17+
- Scene Builder (para diseño visual)
- SQLite (persistencia)

## Estructura

```
proyecto/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/app/
│       │       ├── App.java
│       │       └── controller/
│       └── resources/
│           ├── com/app/
│           │   └── primary.fxml
│           └── styles.css
└── pom.xml
```

## Cómo crear

1. Crear proyecto Maven
2. Agregar dependencia JavaFX
3. Crear App.java main
4. Crear archivos FXML
5. Agregar Controller

## Dependencias Maven

```xml
<dependency>
    <groupId>org.openjfx</groupId>
    <artifactId>javafx-controls</artifactId>
    <version>17</version>
</dependency>
```

## Ejecutar

```bash
mvn clean javafx:run
```

## Diseño con Scene Builder

1. Descargar Scene Builder
2. Crear interfaz visual
3. Exportar como FXML
4. Cargar en JavaFX

## Recursos

- Documentación JavaFX: https://openjfx.io/
- Scene Builder: https://gluonhq.com/products/scene-builder/