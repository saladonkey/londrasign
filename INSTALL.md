# Manual de instalación

## 1. Requerimientos

| Nombre     | Versión | Descripción                         | Instalación              |
| ---------- | ------- | ----------------------------------- | ------------------------ |
| `Maven`    | ^3.8    | Gestor de paquetes para Java        | https://maven.apache.org |
| `Open JDK` | ^11     | Entorno de código abierto para Java | https://openjdk.org/     |

## 2. Instalación

### Clonación del proyecto e instalación de dependencias

```bash
# Clonación del proyecto
git clone https://gitlab.softwarelibre.gob.bo/agetic/correspondencia/correspondencia-firma.git

# Ingresamos dentro de la carpeta del proyecto
cd correspondencia-firma

# Cambiamos a la rama master
git checkout main

# Instalamos dependencias
mvn install
```

### Despliegue de aplicación con maven - java

```bash
    $ mvn clean
    $ mvn package
```

se genera el compilado en target, a continuación ejecutar

```bash
    java -jar target/services-0.0.1-SNAPSHOT.jar
```

### Desplieue de aplicación con docker

En la raiz del proyecto ejecutar

```bash
    docker compose up -d
```
