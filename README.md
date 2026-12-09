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


## @RequestBody
It tells Spring to take the JSON from the request body and convert it into a
Java object. The class needs a no-argument constructor and setter methods.
The JSON keys must match the setter names (`setHolderName` maps to
`holderName`). If a key doesn't match, Spring gives no error, and the field
keeps its default value (`null` for a String, `0.0` for a double).

## @PathVariable
It reads a value from the URL path. It identifies one resource, so it is
always required.
Example: `GET /bank/account/{accountNumber}` fetches one account.
The placeholder name in the mapping must match the Java parameter name, or I
write it explicitly: `@PathVariable("accountNumber") long id`.
Spring converts the text to the parameter type (for example to `long`). If the
conversion fails, it returns 400 Bad Request.

## @RequestParam
It reads a value from the query string after the `?`. It is used to filter,
sort, or page a list.
Example: `GET /bank/transactions?type=debit`.
It is required by default. It becomes optional with `defaultValue` or
`required = false`. If a required one is missing, Spring returns 400 Bad Request.
The query key must match the Java parameter name, or Spring ignores it and uses
the default value, with no error.

## PathVariable vs RequestParam
- PathVariable says WHICH resource: `/bank/account/101`
- RequestParam says HOW to filter: `/bank/transactions?type=debit`
- Both are written before the method parameter, not before the request body.

## @Service
It marks the business logic layer. It tells Spring to create the object of
this class at startup. The rules live in one place (for example, the minimum
opening balance of 500 in `AccountService`), so they are not copied into every
controller method, and they can be tested without an HTTP request.

## Constructor injection
The controller declares the service as a `private final` field and receives it
through its constructor. Spring creates the `AccountService` object and passes
it in, so I never write `new AccountService()`.

## Flow of POST /bank/account
Client -> `AccountController` (`@RequestBody` converts the JSON into a
`CreateAccountRequest`) -> `AccountService.createAccount(holderName,
initialBalance)` -> response returned to the client.