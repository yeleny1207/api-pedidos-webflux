API REST Reactiva de Pedidos



Descripción



API REST desarrollada con Java 21 y Spring Boot WebFlux para la consulta de pedidos, aplicando programación funcional, programación reactiva y pruebas automatizadas.



El proyecto utiliza un repositorio en memoria, sin necesidad de una conexión a una base de datos.



Tecnologías utilizadas



Java 21



Spring Boot 4.2.0



Spring WebFlux



Project Reactor



Maven



JUnit 5



StepVerifier



WebTestClient



Postman



Funcionalidades



Consulta de todos los pedidos.



Filtrado de pedidos aprobados con un total mayor o igual a 100.



Consulta de pedidos mediante su identificador.



Emisión progresiva de pedidos mediante Server-Sent Events (SSE).



Aplicación de expresiones lambda, interfaces funcionales y Streams API.



Manejo de recursos inexistentes mediante respuestas HTTP 404.



Estructura del proyecto



controller: exposición de los endpoints REST.



model: definición de la entidad Pedido.



repository: almacenamiento de pedidos en memoria.



service: implementación de la lógica funcional y reactiva.



Endpoints de la API



Método



Endpoint



Descripción



GET



/api/pedidos



Consulta todos los pedidos.



GET



/api/pedidos/aprobados



Consulta pedidos aprobados con total mayor o igual a 100.



GET



/api/pedidos/{id}



Consulta un pedido por su identificador.



GET



/api/pedidos/eventos



Emite pedidos progresivamente mediante SSE.



Ejecución del proyecto



Requisitos: JDK 21 y conexión a Internet para descargar las dependencias iniciales.



Desde la terminal de Windows, ubicada en la carpeta principal del proyecto, ejecutar:



.\\mvnw.cmd spring-boot:run



La aplicación estará disponible en:



http://localhost:8080/api/pedidos



Ejecución de pruebas



Para ejecutar las pruebas automatizadas:



.\\mvnw.cmd test



El proyecto incluye siete pruebas unitarias del servicio y dos pruebas de integración HTTP mediante WebTestClient.



Las pruebas verifican el filtrado de pedidos, la exclusión de pedidos pendientes, el ordenamiento y eliminación de duplicados, la consulta de identificadores inexistentes y las respuestas HTTP 200 y 404.



Contexto académico



Universidad de las Fuerzas Armadas – ESPE.



Carrera: Ingeniería en Tecnologías de la Información y Comunicación.



Asignatura: Programación Avanzada.



Actividad: Taller Individual 2.1.

