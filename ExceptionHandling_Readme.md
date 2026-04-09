# Exception Handling in Spring Boot

## 1. Detailed Flow of Exception Handling
When an exception occurs in a Spring Boot application, the following flow is typically followed:

1.  **Exception Thrown:** An exception is thrown during the processing of a web request, usually inside a `@Controller` or `@RestController` method.
2.  **Local @ExceptionHandler:** Spring first looks for an `@ExceptionHandler` method defined within the *same* Controller class where the exception occurred.
3.  **Controller Advice (@ControllerAdvice):** If no local handler is found, Spring searches for any classes annotated with `@ControllerAdvice` or `@RestControllerAdvice`. It checks if any of these classes have an `@ExceptionHandler` method that matches the thrown exception type.
4.  **ResponseStatusException / @ResponseStatus:** If no `@ExceptionHandler` is found, Spring checks if the exception itself is annotated with `@ResponseStatus` or if it is a `ResponseStatusException`. If so, it uses the provided status and message.
5.  **Default Error Handling (BasicErrorController):** If no custom handler is found, the exception is propagated to the servlet container. Spring Boot's `BasicErrorController` (registered by default) then takes over.
    - If the request is from a browser, it usually renders a "Whitelabel Error Page" (HTML).
    - If the request is from a REST client (like Postman), it returns a JSON response with details like timestamp, statuscode, and error message.

## 2. @ControllerAdvice vs @RestControllerAdvice
- **`@ControllerAdvice`**: Is a specialization of `@Component` that allows handling exceptions across the whole application in one global handling component. It can be used with both traditional MVC controllers (returning views) and REST controllers.
- **`@RestControllerAdvice`**: Is a convenience annotation that combines `@ControllerAdvice` and `@ResponseBody`. This means that the return value of the methods within the class will be automatically serialized into the response body (typically JSON), which is perfect for RESTful APIs.

**Why do we need them?**
- **Centralized Handling:** Avoid repeating try-catch blocks in every controller.
- **Consistency:** Ensure that all error responses follow the same structure across the entire API.

## 3. Interview Questions & Answers

### **Q: Can we handle multiple exceptions in one method?**
**Answer:**
Yes. `@ExceptionHandler({NullPointerException.class, IllegalArgumentException.class})`.

### **Q: How to return a custom status code (e.g., 404 instead of 500)?**
**Answer:**
We can use `@ResponseStatus(HttpStatus.NOT_FOUND)` on the exception class itself, or return `new ResponseEntity(body, HttpStatus.NOT_FOUND)` from the handler method.

### **Q: What happens if an exception occurs in the filter chain (Spring Security)?**
**Answer:**
`@ControllerAdvice` does **not** catch exceptions thrown in Filters (before reaching the DispatcherServlet). You need to handle these by configuring an `AuthenticationEntryPoint` or `AccessDeniedHandler` in Spring Security, or by creating a custom Filter validation.

## 4. Scenario Based Interview Questions

### **Scenario 1:**
**Q:** You have a `ProductNotFoundException`. In 90% of APIs, you want to return 404, but for one specific Admin API, you want to return 400 Bad Request for the same exception. How to achieve this?
**Answer:**
The global `@RestControllerAdvice` will handle the 404 case. For the Admin Controller, I will define a **local** `@ExceptionHandler(ProductNotFoundException.class)` method inside that specific controller. Spring gives priority to the local controller handler over the global advisor.

### **Scenario 2:**
**Q:** Your application throws a `DataIntegrityViolationException` (DB error) when a duplicate email is registered. The stack trace exposes DB column names. How do you fix this?
**Answer:**
Create a global exception handler for `DataIntegrityViolationException`. In the handler, parse the root cause, but return a sanitized message like "Email already exists" with 409 Conflict status. Do **not** return the raw exception message to the client.

### **Scenario 3:**
**Q:** A client sends invalid JSON (syntax error). The request never reaches your controller. How do you handle this?
**Answer:**
This throws `HttpMessageNotReadableException`. I would add a handler for this specific exception in my global advice to return "400 Bad Request: Malformed JSON" instead of the generic 400 error.

---
*Created on: 2026-02-01*
