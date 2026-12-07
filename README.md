# Spring Boot Basics

## @SpringBootApplication
It tells Spring to start scanning packages from this class's package downward
and to apply auto-configuration.

## SpringApplication.run(...)
It starts the embedded Tomcat server, scans the packages, and creates the
objects for the classes that carry marks like @RestController.

## @RestController
It marks a class as a web request handler. It returns data directly in the
response, not an entire page.

## @GetMapping("/path")
It maps a GET request on that URL to the method. The string the method
returns becomes the HTTP response.

## DTO (Data Transfer Object)
A DTO is a plain, separate Java class that carries only the fields the client
is allowed to see. The internal object (like `Account`) keeps all its data,
and I copy only the safe fields into the DTO before returning it. This stops
sensitive fields like `balance` from leaking into the JSON.
