# JSP Introduction

It is a server-side technology used to develop dynamic web applications using Java.

JSP allows developers to write HTML pages containing Java-related elements. The server processes these pages and generates dynamic HTML content that is sent to the client's browser.

For example, suppose we want to display:

```
Welcome, Dhaneshwar!
Today is Monday.
```

The username and date may change depending on the user and the current date.

Instead of creating separate HTML pages for every user, we can use JSP to generate dynamic content.

## Static HTML vs Dynamic JSP

**\*Static HTML**

```
<!DOCTYPE html>
<html>
<body>
    <h1>Welcome Student</h1>
</body>
</html>
```

**_Dynamic HTML_**

```
<!DOCTYPE html>
<html>
<body>
    <h1>Welcome <%= request.getParameter("name") %></h1>
</body>
</html>
```

### Why do we need JSP when we already have Servlets?

You have already studied Servlets. So, an important question is:

Why do we need JSP when Servlets can generate dynamic HTML?

Consider this Servlet code:

```
response.setContentType("text/html");

response.getWriter().println("<html>");
response.getWriter().println("<body>");

response.getWriter().println("<h1>Welcome Student</h1>");

response.getWriter().println("</body>");
response.getWriter().println("</html>");
```

Imagine writing 100 lines of HTML using println() statements!

It becomes difficult to:

- Design and maintain web pages.
- Modify HTML layouts.
- Separate presentation from business logic.
- Work collaboratively with frontend developers.

JSP solves this problem by allowing us to write HTML directly and embed dynamic Java expressions when required.

**_Servlet vs JSP_**
|Servlet| JSP|
| --|--|
|Java class| HTML-based page|
|HTML generated using Java statements| Java-related elements embedded in HTML|
|Suitable for request processing |Suitable for presentation|
|Business logic can be implemented |Mainly used for displaying dynamic content|
|Extends HttpServlet |Translated into a Servlet|

---

**_Important:_** JSP is not a replacement for Servlets. Both technologies work together.

## How JSP works internally

One of the most important concepts is that a JSP page is internally converted into a Servlet.

When a browser requests a JSP page, the web container processes it.
![alt text](./image.png)

The execution process involves the following steps:

### Step 1: Browser sends a request

```
http://localhost:8080/welcome.jsp
```

### Step 2: Web container receives the request

The web container checks whether the JSP has already been translated and compiled.

### Step 3: JSP translation

The JSP page is translated into a Java Servlet source file.

For example:

```
welcome.jsp
    |
    v
welcome_jsp.java
```

### Step 4: Compilation

The generated Java source file is compiled.

```
welcome_jsp.java
    |
    v
welcome_jsp.class
```

### Step 5: Servlet execution

The generated Servlet executes and produces HTML output.

### Step 6: Response to browser

```
The browser receives the generated HTML.
Browser receives HTML
```

![alt text](./image-1.png)

## JSP Lifecyle

JSP has a lifecycle managed by the web container.

The main lifecycle methods are:
|Method |Description|
|--|--|
|jspInit() |Called once when the JSP servlet is initialized|
|\_jspService() |Processes each request|
|jspDestroy() |Called before the JSP servlet is destroyed|

**_The lifecycle can be represented as:_**

```
JSP Page Requested
       |
       v
Translation
       |
       v
Compilation
       |
       v
jspInit()
       |
       v
_jspService()
       |
       v
Response Generated
       |
       v
jspDestroy() (when destroyed)
```

### Running JSP in your existing IntelliJ project

1. create a new springboot project with spring devtools and web dependency
2. use war packageing
3. follow below folder structure

   ```
   src
   └── main
       ├── java
       │    └── com.example.cookie_demo
       │         ├── CookieDemoApplication.java
       │         └── WelcomeController.java
       │
       ├── resources
       │    └── application.properties
       │
       └── webapp
           └── WEB-INF
               └── jsp
                       └── welcome.jsp
   ```

4. add jsp compiler dependency

   ```
   <dependency>
       <groupId>org.apache.tomcat.embed</groupId>
       <artifactId>tomcat-embed-jasper</artifactId>
   </dependency>
   ```

5. Configure application.properties

   ```
   spring.mvc.view.prefix=/WEB-INF/jsp/
   spring.mvc.view.suffix=.jsp
   ```

   **These properties tell Spring where to find JSP files.**

6. Create WelcomeController.java

   ```
   package com.example.cookie_demo;

   import org.springframework.stereotype.Controller;
   import org.springframework.web.bind.annotation.GetMapping;

   @Controller
   public class WelcomeController {

       @GetMapping("/welcome")
       public String welcome() {

           return "welcome";
       }
   }
   ```

   **@Controller allows Spring MVC to resolve the returned string as a view name.**

7. Create welcome.jsp

   `src/main/webapp/WEB-INF/jsp/welcome.jsp`

   ```
   <!DOCTYPE html>
   <html>
   <head>
    <title>My First JSP</title>
   </head>
   <body>

    <h1>Welcome to Java Server Pages!</h1>

    <%
        String name = "Dhaneshwar";
        int age = 35;
    %>

    <h2>Welcome <%= name %></h2>

    <p>Age: <%= age %></p>

    <p>Current Date: <%= new java.util.Date() %></p>
   </body>
   </html>
   ```

8. Run and test
   Restart your Spring Boot application.

   ```
   http://localhost:8080/welcome
   ```

| Component             | Responsibility              |
| --------------------- | --------------------------- |
| Spring Web            | Handles HTTP requests       |
| Spring MVC Controller | Selects JSP view            |
| Tomcat                | Executes JSP                |
| Jasper                | Translates and compiles JSP |
| JSP                   | Generates dynamic HTML      |
