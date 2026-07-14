# Sumativa 3 - Llanquihue Tour

## Nombre del proyecto

Sumativa3POO

## Autor

* Nombre: Camilo Felipe Labbe Villanueva
* Carrera: Analista Programador Computacional
* Sede: La Florida - Online

## Descripcion

Este proyecto corresponde a la evaluacion sumativa de la semana 8 del ramo Desarrollo Orientado a Objetos I.

El sistema permite registrar y visualizar entidades relacionadas con la agencia Llanquihue Tour mediante una interfaz grafica basica construida con `JOptionPane`.

La solucion aplica conceptos introductorios de Java y Programacion Orientada a Objetos, como clases, objetos, encapsulamiento, herencia, interfaces, polimorfismo, colecciones `ArrayList`, validaciones simples y uso de `instanceof`.

## Funcionalidades principales

* Registrar empleados desde el menu visual.
* Registrar vehiculos desde el menu visual.
* Guardar ambos tipos de objetos en una coleccion comun.
* Listar los registros usando el metodo `mostrarResumen()`.
* Diferenciar el tipo de objeto usando `instanceof`.
* Mostrar la cantidad total de registros ingresados.

## Estructura del proyecto

```text
src/
+-- app/
|   +-- Main.java
+-- model/
|   +-- Registrable.java
|   +-- Persona.java
|   +-- Direccion.java
|   +-- Empleado.java
|   +-- Vehiculo.java
+-- data/
|   +-- GestorEntidades.java
+-- ui/
|   +-- MenuLlanquihueTour.java
+-- service/
|   +-- Gestion.java
+-- util/
    +-- LectorEmpleados.java
```

## Paquetes

* **app:** contiene la clase principal que inicia el programa.
* **model:** contiene las clases e interfaz del modelo.
* **data:** contiene la clase gestora que administra la coleccion de entidades.
* **ui:** contiene el menu visual con `JOptionPane`.
* **service:** conserva la gestion de empleados desarrollada anteriormente.
* **util:** conserva la lectura de empleados desde archivo de texto desarrollada anteriormente.

## Clases e interfaz utilizadas

* **app.Main:** inicia el sistema y abre el menu visual.
* **model.Registrable:** interfaz comun con el metodo `mostrarResumen()`.
* **model.Persona:** clase base para datos personales.
* **model.Direccion:** clase usada como composicion dentro de `Persona`.
* **model.Empleado:** hereda de `Persona` e implementa `Registrable`.
* **model.Vehiculo:** implementa `Registrable`.
* **data.GestorEntidades:** guarda objetos en un `ArrayList<Registrable>`, lista registros, cuenta entidades y diferencia tipos con `instanceof`.
* **ui.MenuLlanquihueTour:** muestra el menu visual para ingresar y visualizar registros.
* **service.Gestion:** clase anterior para gestionar empleados.
* **util.LectorEmpleados:** clase anterior para cargar empleados desde `resources/colaboradores.txt`.

## Conceptos aplicados

* Clases y objetos.
* Atributos privados, constructores, getters y setters.
* Herencia mediante `extends`.
* Interfaz mediante `interface` e `implements`.
* Polimorfismo usando `ArrayList<Registrable>`.
* Validacion de tipos mediante `instanceof`.
* Validaciones basicas con `if` y excepciones.
* Entrada y salida visual mediante `JOptionPane`.
* Estructuras de control `switch`, `do-while`, `if` y `for-each`.

## Repositorio GitHub

Pega aqui el enlace al repositorio.

## Fecha de entrega

13/07/22026
