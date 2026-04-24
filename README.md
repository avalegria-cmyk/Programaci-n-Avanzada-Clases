# Proyecto Java Maven 21 - IoC, Excepciones e Interceptores

Este proyecto implementa en Spring Boot los puntos principales de la investigacion:

- Inyeccion de dependencias (IoC) con inyeccion por constructor.
- Desacoplamiento usando interfaces para notificaciones y pagos.
- Manejo global de excepciones con `@ControllerAdvice` y `@ExceptionHandler`.
- Interceptor HTTP con `preHandle`, `postHandle` y `afterCompletion`.

## Requisitos

- JDK 21
- Maven 3.9+
- IntelliJ IDEA (recomendado)

## Estructura

- `src/main/java/com/universidad/tarea2/notification`: interfaz y servicios de notificacion.
- `src/main/java/com/universidad/tarea2/payment`: interfaz y servicios de pago.
- `src/main/java/com/universidad/tarea2/service`: servicios de negocio desacoplados.
- `src/main/java/com/universidad/tarea2/exception`: manejo global de errores.
- `src/main/java/com/universidad/tarea2/interceptor`: interceptor HTTP.
- `src/main/java/com/universidad/tarea2/config`: registro del interceptor.
- `src/main/java/com/universidad/tarea2/controller`: endpoints de demostracion.

## Ejecutar en IntelliJ IDEA

1. Abrir IntelliJ IDEA.
2. Seleccionar **Open** y elegir la carpeta `ioc-spring-java21`.
3. Esperar a que IntelliJ importe el `pom.xml`.
4. Verificar que el SDK del proyecto sea Java 21.
5. Ejecutar la clase `IocSpringJava21Application`.

## Ejecutar por terminal

```bash
mvn clean spring-boot:run
```

## Endpoints de prueba

Base URL: `http://localhost:8080`

- `GET /api/notificaciones/email`
- `GET /api/notificaciones/sms`
- `GET /api/pagos/tarjeta`
- `GET /api/pagos/paypal`
- `GET /api/errores/ilegal` (debe devolver 400)
- `GET /api/errores/general` (debe devolver 500)

## Ejemplos con curl

```bash
curl http://localhost:8080/api/notificaciones/email
curl http://localhost:8080/api/pagos/paypal
curl http://localhost:8080/api/errores/ilegal
```
