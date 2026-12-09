# Gestión-Hotel - Proyecto Completo (Spring Boot + JPA + Swagger + Security + Frontend)

## Cómo importar en Eclipse IDE
1. Descomprime este archivo ZIP en tu carpeta de trabajo.
2. Abre **Eclipse IDE**.
3. Ve a **File > Import... > Maven > Existing Maven Projects** y haz clic en **Next**.
4. Haz clic en **Browse...** y selecciona la carpeta `gestion-hotel-reservas`.
5. Verifica que aparezca marcado `/pom.xml` y haz clic en **Finish**.
6. Haz clic derecho sobre el proyecto en el *Package Explorer* > **Maven > Update Project...** > **OK**.

## Configuración de Base de Datos
1. Abre `src/main/resources/application.properties`.
2. Reemplaza `CAMBIA_ESTA_CLAVE` por tu contraseña local de MySQL.
3. Hibernate creará automáticamente la base de datos `gestion_hotel` y las tablas `usuarios` y `reservas` al iniciar.

## Ejecución y URLs
1. Abre `src/main/java/com/gestionhotel/GestionHotelApplication.java`.
2. Clic derecho > **Run As > Java Application**.
3. Accede desde tu navegador:
   - **Frontend Web:** `http://localhost:8080/index.html`
   - **Swagger UI:** `http://localhost:8080/swagger-ui/index.html`
   - **Postman:** Importa `postman/GestionHotel_Completo.postman_collection.json`.
