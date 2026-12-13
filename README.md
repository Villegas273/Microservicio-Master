### URL

http://localhost:8081/api/v1/recetas

### CONFIGURACION

#### Base de datos
Mysql Workbench

###### Crear base de datos
create database recetas_db;

###### Credenciales

Resources → application.properties

spring.datasource.username=root<br>
spring.datasource.password=root 

cambiarlas por las credenciales propias.

#### Modificar posibles Errores

###### Arreglar el JDK:

File → Project Structure   usar el JDK 25.

###### Arreglar Maven:

File → Settings → Build, Execution, Deployment → Build Tools → Maven

Maven home path: Bundled (Maven 3)

###### Arreglar Modules:

File → Project Structure → Modules

Lenguaje Level: 25 - Compact sources files, module imports, etc


