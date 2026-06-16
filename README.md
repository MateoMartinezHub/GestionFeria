# Proyecto Final

## Descripción


Aplicación desarrollada en Java 25 utilizando 
como herramienta de gestión de dependencias y construcción.
El proyecto incluye pruebas unitarias con JUnit 5 y Mockito, además de integración continua mediante GitHub Actions.

### Requisitos

* **Java 25**
* **Maven 3.9 o superior**

### Cómo ejecutar el programa

* **Clonar o descargar el proyecto.**
* **Abrir una terminal en la carpeta raíz.**
* **Compilar el proyecto:**
  * mvn clean compile
* **Ejecutar la aplicación desde IntelliJ IDEA o mediante la clase principal correspondiente.**
* Cómo correr los tests.
  * mvn test


### Decisiones técnicas

Se utilizó Java 25 como lenguaje de desarrollo.
Maven se empleó para la gestión de dependencias y el ciclo de construcción.
JUnit 5 se utilizó para las pruebas unitarias.
Mockito se utilizó para simular dependencias durante los tests.
Se realizó una refactorización del código para mejorar la legibilidad y mantenibilidad siguiendo SOLID.
Para un futuro queda la creacion de una clase que formatee y muestre los datos, ya que 
por ahora lo dejamos como esta. Esto rompe un poco SRP.
Se aplicó el patrón de diseño [
falsa Facade para GestorFeria, 
Strategy para los Descuentos, 
Dto para las VentasProcesadas,
Strategy en Reporte,
Dto para Reportes,
Aplicamos una mini diseño en capas, con repositorios y servicios].
La lógica de negocio se mantuvo separada de las responsabilidades auxiliares.
Se implementó integración continua mediante GitHub Actions.
El pipeline ejecuta automáticamente los tests en cada actualización del repositorio.

[Daleve Camilo, Fornier Kevin, Martinez Mateo]