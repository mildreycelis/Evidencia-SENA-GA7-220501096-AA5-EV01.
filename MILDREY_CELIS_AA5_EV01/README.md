# Servicio web de registro e inicio de sesión

**Aprendiz:** Mildrey Celis  
**Evidencia:** GA7-220501096-AA5-EV01  
**Tecnología:** Java 17, Spring Boot 3, Maven, Spring Data JPA, H2 y BCrypt.

## Descripción
API REST que permite registrar usuarios e iniciar sesión. La contraseña se almacena como hash BCrypt y no en texto plano.

## Requisitos
- JDK 17 o superior.
- Maven 3.8 o superior.

## Ejecución
Desde la carpeta del proyecto:
```bash
mvn spring-boot:run
```
La API queda disponible en `http://localhost:8080`.

## Endpoints

### Registrar usuario
`POST http://localhost:8080/api/auth/registro`

```json
{
  "usuario": "mildrey",
  "contrasena": "ClaveSegura123"
}
```
Respuesta esperada (HTTP 201):
```json
{"mensaje":"Registro realizado satisfactoriamente"}
```

### Iniciar sesión
`POST http://localhost:8080/api/auth/login`

```json
{
  "usuario": "mildrey",
  "contrasena": "ClaveSegura123"
}
```
Respuesta correcta (HTTP 200):
```json
{"mensaje":"Autenticación satisfactoria"}
```
Si el usuario o la contraseña no coinciden, responde HTTP 400:
```json
{"mensaje":"Error en la autenticación"}
```

## Pruebas
Se pueden ejecutar las solicitudes con Postman o Thunder Client. Primero registrar un usuario y luego probar el inicio de sesión con la misma contraseña. Para validar el error, usar una contraseña incorrecta.

## Versionamiento con Git
```bash
git init
git add .
git commit -m "Versión inicial: servicio web de autenticación"
```
Luego crea un repositorio vacío en GitHub y ejecuta (reemplaza la URL por la URL real de tu repositorio):
```bash
git branch -M main
git remote add origin https://github.com/USUARIO/REPOSITORIO.git
git push -u origin main
```

## Consideraciones
La base H2 está configurada en memoria: los usuarios se eliminan al detener la aplicación. Es adecuada para demostración académica; para producción se debe configurar una base de datos persistente, HTTPS, políticas de contraseñas, limitación de intentos y tokens/sesiones.
