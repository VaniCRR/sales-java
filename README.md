🧩 Challenge Java – Parte 1

📋 Descripción

Este proyecto corresponde a la primera parte del Challenge Java, que consiste en el desarrollo de una API REST para la gestión de puntos de venta (sales) y sus recaudaciones (amount).
La aplicación está construida con Spring Boot y mantiene los datos en memoria, sin conexión a una base de datos externa.

🚀 Tecnologías utilizadas

- Java 17
- Spring Boot 3
- Maven
- Lombok


🏗️ Estructura del proyecto

com.challenge

├── controller       # Controladores REST

├── service          # Lógica de negocio

├── model            # Clases de dominio (entidades)

└── repository       # Implementación in-memory


⚙️ Cómo ejecutar la aplicación

1. Clonar el repositorio: git clone https://github.com/VaniCRR/sales-java.git
2. Entrar al directorio del proyecto: cd challenge-java
3. Compilar y ejecutar: mvn spring-boot:run

La API estará disponible en:

👉 http://localhost:8080

📌 Endpoints disponibles

- GET     /sales               --> Lista todos los puntos de venta
- GET     /sales/{id}          --> Obtiene un punto de venta por ID
- POST    /sales               --> Crea un nuevo punto de venta
- PUT     /sales/{id}          --> Actualiza un punto de venta existente
- DELETE  /sales/{id}          --> Elimina un punto de venta
- GET     /sales/max           --> Devuelve el punto con mayor recaudación
- GET     /sales/top5          --> Devuelve los 5 puntos con mayor recaudación
- GET     /sales/ordered       --> Lista los puntos ordenados por recaudación (descendente)
- GET     /sales/average       --> Calcula el promedio de recaudación

🧪 Colección de Postman

Para importar la colección incluida en el repositorio para y todos los endpoints fácilmente:

📁 [Challenge_API_Postman_Collection.json](https://vaniacromero-6123717.postman.co/workspace/Vania-Romero's-Workspace~c8566649-ea75-4c2c-850d-8c213ef40085/collection/48460777-0c1b52e7-a50a-44ae-a13b-c33b644e3ffb?action=share&source=copy-link&creator=48460777)

👩‍💻 Autora

Vania Romero

Desarrolladora Java

📧 vania.romero@accenture.com