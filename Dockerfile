# Usamos una imagen de Java ligera (ajusta la versión a la tuya, ej: 17, 21 o 25)
FROM eclipse-temurin:21-jdk-alpine

# Directorio de trabajo dentro del contenedor
WORKDIR /app

# Copiamos el archivo JAR generado a nuestro contenedor
COPY target/*.jar app.jar

# Exponemos el puerto 8080 (el que usa Spring por defecto)
EXPOSE 8080

# Comando para ejecutar la aplicación
ENTRYPOINT ["java", "-jar", "app.jar"]