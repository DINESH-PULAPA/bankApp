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
