***CONVERSOR DE MONEDAS - PROYECTO JAVA(API ExchangeRate)***

Un conversor de monedas hecho en jAVA + MAVEN, que consume la API publica 
de ExchangeRate API para realizar conversiones reales entre monedas 
de todo el mundo.
Incluye un menu interactivpo en la consola,colores ,validaciones y 
opcion para ver todas las tasas disponibles desde una moneda base 

***FUNCIONALIDADES***

- Convertir un monto entre dos monedas (ej: USD -> MXN )
- Mostrar todas las tasas disponibles desde una moneda base 
- Conexion a API real mediante HTTP GET
- Manejo de modelos (DTOs) para respuestas JSON 
- Estructura limpia por capas(api,models,service)
- Interfaz de texto amigable y con colores para una mejor experiencia visual 

***ESTRUCTURA DEL PROYECTO***

css
src/
  main/ 
    java/
      com.conversor/
         api/
           Api.Client.Java
         models/  
            ConversionResultado.java 
            LatestRates.java
         service/
             CurrencyService.java
         Main.java     
         

***TECNOLOGIAS USADAS***

- Java 25 
- Maven
- Gson (para parsear JSON)
- HttpURLConnection
- ExchangeRate API (gratuita)


***REQUISITOS***

Antes de ejecutar,necesitas:

1. Java 25 o inferior
2. Maven 
3. Una API KEY gratuita:

http://www.Exchangerate-api.com/

***COMO EJECUTAR EL PROYECTO***

1. Clona o descarga este repositorio 
2. Abre una terminal en la carpeta del proyecto 
3. Ejecuta 

mvn clean install 
mvn exec:java -Dexec.mainClass="com.conversor.Main

***EJEMPLO DE USO***

================================================
       ***CONVERSOR DE MONEDAS*** 
================================================

Moneda origen (ej: USD):USD
Moneda destino (ej: MXN): MXN 
Cantidad a convertir:100

================================================
        ***RESULTADO***
================================================

- De:USD
- A:MXN
- Tasa:19.82
- Total:1982.00

***NOTA IMPORTANTE***

Este conversor usa una API gratuita 
Los limites depende del tipo de cuenta que selecciones 
en ExchangeRate 

***MEJORAS FUTURAS***

- Menu principal con mas opciones 
- Historial de conversiones 
- Validacion de codigos de moneda 
- Interfaz grafica con JavaFX

***CONTRIBUCIONES***

Pull requests y sugerencias son bienvenidas!
Sientete libre de mejorar el proyecto

***LICENCIA***

Este proyecto es de uso libre, interactivo y educativo.



                    