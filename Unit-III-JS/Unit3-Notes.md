# UNIT NOTES 3

# SCRIPTING – JAVASCRIPT

## Introduction to JavaScript

### What is JavaScript?

JavaScript is a high-level, interpreted (or just-in-time compiled), dynamically typed programming language primarily used to develop interactive and dynamic web applications.

It enables developers to add functionality to HTML web pages and make them interactive.

HTML defines the structure of a webpage, CSS defines its appearance, and JavaScript defines its behavior.

### Why JavaScript is Required

Consider a webpage containing a login form.

- HTML creates the username and password fields.
- CSS provides styling to the login form.
- JavaScript validates the entered username and password before submitting the form.

Without JavaScript, webpages would mostly display static information.

### Features of JavaScript

1. Lightweight: JavaScript is relatively lightweight and easy to learn.
2. Interpreted/JIT compiled: Modern JavaScript engines compile code for efficient execution.
3. Dynamically typed: Variables can hold different types of values.
4. Object-based: JavaScript supports objects and object-oriented programming.
5. Event-driven: It can respond to user actions such as clicking, typing, and submitting forms.
6. Platform-independent: It runs in browsers across different operating systems.
7. Asynchronous programming: It supports callbacks, promises, and async/await.
8. Client-side scripting: It can execute in the user's browser.
9. Server-side programming: JavaScript can also execute on servers using Node.js.

### Ways to Include JavaScript in HTML

There are three common methods.

**1. Inline JavaScript**

JavaScript is written directly inside an HTML element.

```html
<!DOCTYPE html>
<html>
  <body>
    <button onclick="alert('Hello Students!')">Click Me</button>
  </body>
</html>
```

**2. Internal JavaScript**

JavaScript is written inside the `<script>` tag.

```html
<!DOCTYPE html>
<html>
  <body>
    <h2>JavaScript Example</h2>

    <script>
      document.write("Welcome to JavaScript!");
    </script>
  </body>
</html>
```

**3. External JavaScript**

JavaScript is written in a separate `.js` file.

index.html:

```html
<!DOCTYPE html>
<html>
  <body>
    <h2>External JavaScript</h2>

    <script src="script.js"></script>
  </body>
</html>
```

script.js:

```javascript
console.log("JavaScript loaded successfully");
alert("Welcome Students!");
```

External JavaScript is recommended for larger applications because it separates HTML structure from application logic.

---

## JavaScript Document Object Model (DOM)

### Introduction to DOM

DOM stands for Document Object Model.

The DOM is a programming interface that represents an HTML document as a hierarchical tree of objects.

JavaScript uses the DOM to access, modify, add, or remove HTML elements and their content.

For example, consider the following HTML:

```html
<html>
  <body>
    <h1 id="heading">Hello Students</h1>
    <p>This is a paragraph.</p>
  </body>
</html>
```

The browser represents this document as a tree-like structure.

```text
Document
   |
   HTML
   |
   BODY
   |--------- H1
   |           |
   |        Hello Students
   |
   |--------- P
               |
          This is a paragraph
```

The `document` object represents the loaded HTML document.

### Accessing HTML Elements

JavaScript provides several methods to access HTML elements.

**1. getElementById()**

Selects an element using its ID.

```html
<h2 id="title">Welcome</h2>

<script>
  let element = document.getElementById("title");

  console.log(element);
</script>
```

**2. getElementsByClassName()**

Selects elements using their class name.

```html
<p class="message">First Paragraph</p>
<p class="message">Second Paragraph</p>

<script>
  let elements = document.getElementsByClassName("message");

  console.log(elements[0].innerHTML);
  console.log(elements[1].innerHTML);
</script>
```

**3. getElementsByTagName()**

Selects elements using their HTML tag name.

```javascript
let paragraphs = document.getElementsByTagName("p");

console.log(paragraphs.length);
```

**4. querySelector()**

Selects the first element matching a CSS selector.

```javascript
let heading = document.querySelector("#title");
let paragraph = document.querySelector(".message");
```

**5. querySelectorAll()**

Selects all elements matching a CSS selector.

```javascript
let elements = document.querySelectorAll(".message");

elements.forEach((element) => {
  console.log(element.textContent);
});
```

### Modifying HTML Content

JavaScript provides properties to modify element content.

**innerHTML**

Changes the HTML content of an element.

```html
<h2 id="demo">Old Content</h2>

<script>
  document.getElementById("demo").innerHTML = "<b>New Content</b>";
</script>
```

Output: New Content (displayed in bold).

**textContent**

Changes or retrieves only the text content.

```javascript
document.getElementById("demo").textContent = "JavaScript DOM";
```

Unlike `innerHTML`, `textContent` does not interpret the assigned string as HTML.

### Modifying HTML Attributes

JavaScript can change HTML attributes using `setAttribute()` and `getAttribute()`.

```html
<img id="myImage" src="old.jpg" />

<script>
  let image = document.getElementById("myImage");

  image.setAttribute("src", "new.jpg");

  console.log(image.getAttribute("src"));
</script>
```

### Modifying CSS Using JavaScript

JavaScript can modify the CSS properties of an HTML element.

```html
<h2 id="heading">Welcome</h2>

<script>
  let heading = document.getElementById("heading");

  heading.style.color = "blue";
  heading.style.backgroundColor = "yellow";
  heading.style.fontSize = "30px";
</script>
```

### Creating and Removing Elements

**Creating an element**

```html
<div id="container"></div>

<script>
  let paragraph = document.createElement("p");

  paragraph.textContent = "New paragraph created.";

  document.getElementById("container").appendChild(paragraph);
</script>
```

**Removing an element**

```javascript
let element = document.getElementById("demo");

element.remove();
```

### Important Document Properties and Methods

| Property/Method    | Description                    |
| ------------------ | ------------------------------ |
| document.title     | Returns or changes page title  |
| document.URL       | Returns document URL           |
| document.body      | Accesses body element          |
| document.forms     | Returns collection of forms    |
| document.images    | Returns collection of images   |
| document.links     | Returns collection of links    |
| getElementById()   | Selects element by ID          |
| querySelector()    | Selects first matching element |
| createElement()    | Creates a new element          |
| write()            | Writes content into document   |
| addEventListener() | Registers an event listener    |

Note: `document.write()` is generally discouraged in modern applications because it can overwrite the document after loading.

---

## JavaScript Forms

### Introduction to Forms

An HTML form is used to collect information from users.

Examples include:

- Login forms
- Registration forms
- Feedback forms
- Contact forms
- Online examination forms

HTML provides the `<form>` element, while JavaScript is used to validate and process the entered data.

### Creating a Simple Form

```html
<!DOCTYPE html>
<html>
  <body>
    <h2>Student Registration</h2>

    <form id="studentForm">
      <label>Name:</label>
      <input type="text" id="name" />

      <br /><br />

      <label>Email:</label>
      <input type="email" id="email" />

      <br /><br />

      <button type="submit">Register</button>
    </form>

    <script>
      document
        .getElementById("studentForm")
        .addEventListener("submit", function (event) {
          event.preventDefault();

          let name = document.getElementById("name").value;

          let email = document.getElementById("email").value;

          console.log(name);
          console.log(email);
        });
    </script>
  </body>
</html>
```

### Important Form Elements

| Element      | Purpose                      |
| ------------ | ---------------------------- |
| `<form>`     | Defines a form               |
| `<input>`    | Accepts user input           |
| `<textarea>` | Accepts multiline text       |
| `<select>`   | Creates dropdown list        |
| `<option>`   | Defines dropdown options     |
| `<button>`   | Creates a button             |
| `<label>`    | Defines a label for an input |

### Accessing Form Values

The `.value` property is used to retrieve the value entered by the user.

```javascript
let username = document.getElementById("username").value;
```

For checkbox inputs, use `.checked`.

```javascript
let accepted = document.getElementById("terms").checked;
```

### Form Validation

Form validation ensures that users enter valid information before submitting the form.

Common validations include:

1. Required field validation.
2. Email validation.
3. Password length validation.
4. Mobile number validation.
5. Password confirmation.
6. Numeric range validation.

**Example: Registration Form Validation**

```html
<!DOCTYPE html>
<html>
  <body>
    <h2>Registration Form</h2>

    <form id="registerForm">
      Name:
      <input type="text" id="name" />
      <br /><br />

      Email:
      <input type="text" id="email" />
      <br /><br />

      Password:
      <input type="password" id="password" />
      <br /><br />

      <button type="submit">Register</button>
    </form>

    <p id="result"></p>

    <script>
      document
        .getElementById("registerForm")
        .addEventListener("submit", function (event) {
          event.preventDefault();

          let name = document.getElementById("name").value;
          let email = document.getElementById("email").value;
          let password = document.getElementById("password").value;

          let result = document.getElementById("result");

          if (name.trim() === "") {
            result.textContent = "Name is required";
            return;
          }

          if (!email.includes("@")) {
            result.textContent = "Invalid email";
            return;
          }

          if (password.length < 6) {
            result.textContent = "Password must contain at least 6 characters";
            return;
          }

          result.textContent = "Registration successful";
        });
    </script>
  </body>
</html>
```

### HTML Form Events

| Event  | Description                                         |
| ------ | --------------------------------------------------- |
| submit | Occurs when a form is submitted                     |
| change | Occurs when an input value changes and is committed |
| input  | Occurs when the user changes an input value         |
| focus  | Occurs when an element receives focus               |
| blur   | Occurs when an element loses focus                  |
| reset  | Occurs when a form is reset                         |

### preventDefault()

The `preventDefault()` method prevents the browser's default action.

For example, submitting a form normally causes a page navigation or request.

```javascript
event.preventDefault();
```

It prevents this default behavior so JavaScript can validate or process the data first.

---

## JavaScript Statements

### Introduction

A JavaScript statement is an instruction executed by the JavaScript engine.

Statements are used to perform operations such as declaring variables, making decisions, repeating instructions, and calling functions.

### Variable Declaration Statements

JavaScript provides three commonly used variable declaration keywords.

**var**

```javascript
var age = 20;
var age = 25;
```

- Function-scoped.
- Can be redeclared.
- Can be reassigned.

**let**

```javascript
let marks = 80;
marks = 90;
```

- Block-scoped.
- Cannot be redeclared in the same scope.
- Can be reassigned.

**const**

```javascript
const PI = 3.14159;
```

- Block-scoped.
- Cannot be reassigned.
- Must be initialized during declaration.

### Conditional Statements

**if statement**

```javascript
let age = 20;

if (age >= 18) {
  console.log("Eligible to vote");
}
```

**if-else statement**

```javascript
let marks = 45;

if (marks >= 40) {
  console.log("Pass");
} else {
  console.log("Fail");
}
```

**if-else-if statement**

```javascript
let marks = 85;

if (marks >= 90) {
  console.log("Grade A+");
} else if (marks >= 80) {
  console.log("Grade A");
} else if (marks >= 60) {
  console.log("Grade B");
} else {
  console.log("Grade C");
}
```

**switch statement**

```javascript
let day = 3;

switch (day) {
  case 1:
    console.log("Monday");
    break;

  case 2:
    console.log("Tuesday");
    break;

  case 3:
    console.log("Wednesday");
    break;

  default:
    console.log("Invalid day");
}
```

### Looping Statements

Loops execute a block of code repeatedly.

**for loop**

```javascript
for (let i = 1; i <= 5; i++) {
  console.log(i);
}
```

Output:

```text
1
2
3
4
5
```

**while loop**

```javascript
let i = 1;

while (i <= 5) {
  console.log(i);
  i++;
}
```

**do-while loop**

```javascript
let i = 1;

do {
  console.log(i);
  i++;
} while (i <= 5);
```

The do-while loop executes its body at least once.

### Jump Statements

**break**

Terminates a loop or switch statement.

```javascript
for (let i = 1; i <= 10; i++) {
  if (i === 5) {
    break;
  }

  console.log(i);
}
```

Output: 1, 2, 3, 4.

**continue**

Skips the current iteration.

```javascript
for (let i = 1; i <= 5; i++) {
  if (i === 3) {
    continue;
  }

  console.log(i);
}
```

Output: 1, 2, 4, 5.

**return**

Terminates function execution and optionally returns a value.

```javascript
function add(a, b) {
  return a + b;
}
```

### Exception Handling Statements

JavaScript provides `try`, `catch`, and `finally` for exception handling.

```javascript
try {
  let result = 10 / 0;

  console.log(result);
} catch (error) {
  console.log("Error occurred");
} finally {
  console.log("Execution completed");
}
```

The `finally` block executes whether an exception occurs or not.

---

## JavaScript Functions

### Introduction

A function is a reusable block of code designed to perform a specific task.

Functions help divide large programs into smaller, manageable modules.

### Advantages of Functions

1. Code reusability.
2. Reduced code duplication.
3. Better program organization.
4. Easier testing and debugging.
5. Improved maintainability.

### Function Declaration

Syntax:

```javascript
function functionName(parameters) {
  // Statements
  return value;
}
```

Example:

```javascript
function add(a, b) {
  let sum = a + b;

  return sum;
}

let result = add(10, 20);

console.log(result);
```

Output:

```text
30
```

### Function Without Parameters

```javascript
function display() {
  console.log("Welcome to JavaScript");
}

display();
```

### Function With Parameters

```javascript
function square(number) {
  return number * number;
}

console.log(square(5));
```

Output: 25.

### Function Expression

A function can be assigned to a variable.

```javascript
const multiply = function (a, b) {
  return a * b;
};

console.log(multiply(5, 4));
```

### Arrow Functions

Arrow functions provide a shorter syntax for writing functions.

```javascript
const add = (a, b) => {
  return a + b;
};

console.log(add(10, 20));
```

For a single expression, the return statement can be omitted.

```javascript
const square = (number) => number * number;

console.log(square(5));
```

### Default Parameters

Default parameters provide values when arguments are not supplied.

```javascript
function greet(name = "Student") {
  console.log("Hello " + name);
}

greet("Rahul");
greet();
```

Output:

```text
Hello Rahul
Hello Student
```

### Rest Parameters

Rest parameters allow a function to accept multiple arguments as an array.

```javascript
function sum(...numbers) {
  let total = 0;

  for (let number of numbers) {
    total += number;
  }

  return total;
}

console.log(sum(10, 20, 30, 40));
```

Output: 100.

### Callback Functions

A callback is a function passed as an argument to another function.

```javascript
function calculate(a, b, operation) {
  return operation(a, b);
}

function add(x, y) {
  return x + y;
}

function multiply(x, y) {
  return x * y;
}

console.log(calculate(10, 5, add));
console.log(calculate(10, 5, multiply));
```

Output:

```text
15
50
```

### Recursive Functions

A recursive function calls itself.

Example: Factorial calculation.

```javascript
function factorial(n) {
  if (n === 0 || n === 1) {
    return 1;
  }

  return n * factorial(n - 1);
}

console.log(factorial(5));
```

Output:

```text
120
```

### Scope of Variables

Scope determines where a variable can be accessed.

- Global scope: Accessible throughout the relevant global environment.
- Function scope: Accessible within the function in which it is declared using `var`.
- Block scope: Accessible within the block in which it is declared using `let` or `const`.

Example:

```javascript
let globalValue = 100;

function display() {
  let localValue = 50;

  console.log(globalValue);
  console.log(localValue);
}

display();
```

---

## JavaScript Objects

An object is a collection of related data and functionality stored as key-value pairs.

Objects represent real-world entities such as students, employees, cars, and products.

For example, a student may have:

- Roll number
- Name
- Branch
- Marks

These properties can be grouped into one object.

### Creating an Object Using Object Literal

```javascript
const student = {
  rollNumber: 101,

  name: "Rahul",

  branch: "CSE",

  marks: 85,
};

console.log(student);
```

### Accessing Object Properties

There are two common methods.

**Dot notation**

```javascript
console.log(student.name);
console.log(student.marks);
```

**Bracket notation**

```javascript
console.log(student["name"]);
console.log(student["marks"]);
```

Bracket notation is useful when property names are stored in variables or contain special characters.

### Modifying Object Properties

```javascript
student.name = "Amit";

student.marks = 90;

console.log(student);
```

### Adding and Deleting Properties

```javascript
student.email = "amit@gmail.com";

delete student.branch;

console.log(student);
```

### Methods in Objects

A function defined inside an object is called a method.

```javascript
const student = {
  name: "Rahul",

  marks: 85,

  display: function () {
    console.log("Name: " + this.name);

    console.log("Marks: " + this.marks);
  },
};

student.display();
```

The `this` keyword refers to the object associated with the method invocation in this example.

### Constructor Functions

Constructor functions provide a way to create multiple objects with similar structures.

```javascript
function Student(roll, name, marks) {
  this.roll = roll;

  this.name = name;

  this.marks = marks;
}

const s1 = new Student(101, "Rahul", 85);

const s2 = new Student(102, "Amit", 90);

console.log(s1.name);

console.log(s2.name);
```

### Classes in JavaScript

Modern JavaScript also provides class syntax.

```javascript
class Student {
  constructor(roll, name) {
    this.roll = roll;

    this.name = name;
  }

  display() {
    console.log(this.roll, this.name);
  }
}

const s1 = new Student(101, "Rahul");

s1.display();
```

JavaScript classes use prototype-based inheritance internally.

### Object Destructuring

Destructuring extracts properties from an object.

```javascript
const student = {
  name: "Rahul",
  marks: 90,
};

const { name, marks } = student;

console.log(name);
console.log(marks);
```

### Built-in JavaScript Objects

| Object | Purpose                        |
| ------ | ------------------------------ |
| Math   | Mathematical operations        |
| Date   | Date and time operations       |
| String | String manipulation            |
| Number | Numeric operations             |
| Array  | Collection of elements         |
| Object | Object-related operations      |
| JSON   | JSON conversion and processing |

Example:

```javascript
console.log(Math.sqrt(25));

console.log(Math.max(10, 20, 30));

console.log(new Date());

console.log("JavaScript".length);
```

---

## Introduction to AJAX

AJAX stands for Asynchronous JavaScript and XML.

It is a technique used to communicate with a web server asynchronously without requiring the entire webpage to reload.

AJAX allows a webpage to send and receive data in the background and update only the required portion of the webpage.

Although XML appears in the name, modern AJAX applications commonly exchange JSON data.

### Why AJAX is Required

Consider a student result portal.

Suppose a student enters their roll number and clicks the Search button.

Without AJAX:

1. The browser sends a request to the server.
2. The server processes the request.
3. The complete webpage is returned.
4. The browser reloads the page.

With AJAX:

1. The student enters the roll number.
2. JavaScript sends a request to the server.
3. The server processes the request.
4. The server returns student information.
5. JavaScript updates only the result section.

The complete webpage does not need to reload.

### Working of AJAX

```text
        USER
          |
          | Performs an action
          v
     HTML + DOM
          |
          v
      JavaScript
          |
          | AJAX Request
          v
       WEB SERVER
          |
          v
      APPLICATION
          |
          v
       DATABASE
          |
          v
       WEB SERVER
          |
          | JSON/XML Response
          v
      JavaScript
          |
          v
      DOM Update
          |
          v
       USER
```

### Components of AJAX

1. HTML: Defines webpage structure.
2. CSS: Defines presentation.
3. DOM: Allows modification of webpage elements.
4. JavaScript: Controls application logic.
5. XMLHttpRequest or Fetch API: Communicates with the server.
6. Server-side technology: Processes requests and generates responses.
7. Data format: JSON or XML.

### XMLHttpRequest Object

The `XMLHttpRequest` object is a browser API used to send HTTP requests and receive server responses.

Important methods:

| Method              | Description                 |
| ------------------- | --------------------------- |
| open()              | Initializes an HTTP request |
| send()              | Sends the request           |
| setRequestHeader()  | Sets HTTP request headers   |
| getResponseHeader() | Retrieves a response header |

Important properties:

| Property           | Description                     |
| ------------------ | ------------------------------- |
| readyState         | Represents request state        |
| status             | HTTP response status code       |
| responseText       | Response as text                |
| responseXML        | Response as XML                 |
| onreadystatechange | Event handler for state changes |

### Ready State Values

| Value | Description      |
| ----- | ---------------- |
| 0     | UNSENT           |
| 1     | OPENED           |
| 2     | HEADERS_RECEIVED |
| 3     | LOADING          |
| 4     | DONE             |

### AJAX Example Using XMLHttpRequest

```
<!doctype html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <title>Document</title>
    <style>
      button {
        height: 40px;
        width: 125px;
      }
      img {
        height: 300px;
        width: 300px;
        display: block;
      }
    </style>
  </head>
  <body>
    <h2>AJAX (Asynchronous JavaScript and XML)</h2>
    <p id="loader"></p>

    <img id="pic" src="" alt="Dog Pic will show here" />
    <button id="dogBtn">Get Random Dog</button>
    <script>
      const loader = document.getElementById("loader");
      const dogButton = document.getElementById("dogBtn");
      const picBox = document.getElementById("pic");

      dogButton.addEventListener("click", async () => {
        loader.innerHTML = "Loading...";
        const resp = await fetch("https://dog.ceo/api/breeds/image/random");
        if (!resp.ok) console.log("Error in getting dog image");
        else {
          loader.innerHTML = "";
          const data = await resp.json();
          picBox.src = data.message;
        }
      });
    </script>
  </body>
</html>
```

This example uses a publicly available demonstration API. Internet connectivity is required.

### Advantages of AJAX

1. No need to reload the complete webpage.
2. Faster and more interactive user experience.
3. Reduces unnecessary data transfer.
4. Supports asynchronous communication.
5. Improves responsiveness.
6. Useful for dynamic web applications.

### Limitations of AJAX

1. Requires JavaScript support.
2. Cross-origin requests may require CORS configuration.
3. Network failures must be handled.
4. Improper implementation can create security vulnerabilities.
5. Search engine indexing may require additional considerations.

### Applications of AJAX

- Live search suggestions.
- Online examination portals.
- Student result portals.
- Chat applications.
- Shopping carts.
- Dynamic dashboards.
- Form validation and submission.

---

# NETWORKING – JAVA NETWORK PROGRAMMING

## 1. Introduction to Computer Networking

A computer network is a collection of interconnected computing devices that communicate with each other to share data, resources, and services.

Examples:

- Internet
- Local Area Network (LAN)
- College computer laboratory network
- Office network
- Wireless network

### Java Networking

Java provides networking APIs through the `java.net` package.

The package provides classes and interfaces for:

1. IP address handling.
2. TCP client-server communication.
3. UDP communication.
4. URL handling.
5. URL connections.
6. Datagram communication.

Important Java networking classes:

| Class          | Purpose                               |
| -------------- | ------------------------------------- |
| InetAddress    | Represents an IP address              |
| Socket         | Creates a TCP client socket           |
| ServerSocket   | Creates a TCP server socket           |
| URL            | Represents a Uniform Resource Locator |
| URLConnection  | Represents a connection to a URL      |
| DatagramSocket | Sends and receives UDP packets        |
| DatagramPacket | Represents a UDP packet               |

---

## Internet Addressing

Internet addressing is a mechanism used to uniquely identify devices and services participating in a network.

Every device communicating over an IP network uses an IP address.

An IP address helps identify the destination and source of network communication.

### Types of IP Addresses

There are two major versions of IP addressing.

**1. IPv4**

IPv4 stands for Internet Protocol version 4.

It uses a 32-bit address.

It is represented using four decimal numbers separated by dots.

Example:

```text
192.168.1.10
```

Each part contains a value between 0 and 255.

IPv4 provides approximately 4.3 billion possible addresses.

**2. IPv6**

IPv6 stands for Internet Protocol version 6.

It uses a 128-bit address.

It is represented using hexadecimal numbers separated by colons.

Example:

```text
2001:db8:85a3::8a2e:370:7334
```

IPv6 was developed to overcome the limitations of IPv4 address availability.

### Difference Between IPv4 and IPv6

| IPv4                 | IPv6                    |
| -------------------- | ----------------------- |
| 32-bit address       | 128-bit address         |
| Decimal notation     | Hexadecimal notation    |
| Four octets          | Eight groups of 16 bits |
| Uses dotted notation | Uses colon notation     |
| Example: 192.168.1.1 | Example: 2001:db8::1    |

### Public and Private IP Addresses

**Public IP Address**

A public IP address is globally routable on the Internet.

It is generally assigned by an Internet Service Provider or network administrator.

**Private IP Address**

A private IP address is used within a private network.

Common private IPv4 ranges:

| Class   | Private IP Range              |
| ------- | ----------------------------- |
| Class A | 10.0.0.0 – 10.255.255.255     |
| Class B | 172.16.0.0 – 172.31.255.255   |
| Class C | 192.168.0.0 – 192.168.255.255 |

Private addresses are not directly routable over the public Internet.

### MAC Address vs IP Address

| MAC Address                                           | IP Address                                                |
| ----------------------------------------------------- | --------------------------------------------------------- |
| Identifies a network interface at the data-link layer | Identifies a network interface's network-layer address    |
| Usually assigned by the manufacturer                  | Assigned through manual configuration or network services |
| Generally associated with Layer 2 communication       | Used for Layer 3 routing                                  |
| Example: 00:1A:2B:3C:4D:5E                            | Example: 192.168.1.10                                     |

---

## InetAddress Class

`InetAddress` is a class available in the `java.net` package.

It represents an Internet Protocol address.

It provides methods to retrieve hostnames and IP addresses.

It supports both IPv4 and IPv6 addresses.

Import statement:

```java
import java.net.InetAddress;
```

### Creating InetAddress Objects

The `InetAddress` class does not provide public constructors.

Objects are created using its static factory methods.

### Factory Methods of InetAddress

A factory method is a static method used to create and return an object.

Important factory methods:

| Method                    | Description                                  |
| ------------------------- | -------------------------------------------- |
| getLocalHost()            | Returns the address of the local host        |
| getByName(String host)    | Returns the address of the specified host    |
| getAllByName(String host) | Returns all addresses associated with a host |
| getByAddress(byte[] addr) | Creates an InetAddress using an IP address   |
| getLoopbackAddress()      | Returns the loopback address                 |

### Example: getLocalHost()

```java
import java.net.*;

public class LocalHostExample {

    public static void main(String[] args)
            throws Exception {

        InetAddress address =
            InetAddress.getLocalHost();

        System.out.println("Host Name: "
            + address.getHostName());

        System.out.println("IP Address: "
            + address.getHostAddress());

    }
}
```

Possible output:

```text
Host Name: DESKTOP-ABC
IP Address: 192.168.1.5
```

The actual output depends on the computer's network configuration.

### Example: getByName()

This method returns the IP address of a specified hostname.

```java
import java.net.*;

public class HostExample {

    public static void main(String[] args)
            throws Exception {

        InetAddress address =
            InetAddress.getByName("www.google.com");

        System.out.println("Host: "
            + address.getHostName());

        System.out.println("IP: "
            + address.getHostAddress());

    }
}
```

Note: Internet connectivity and successful DNS resolution are required.

### Example: getAllByName()

A hostname may be associated with multiple IP addresses.

```java
import java.net.*;

public class AllAddresses {

    public static void main(String[] args)
            throws Exception {

        InetAddress addresses[] =
            InetAddress.getAllByName("www.google.com");

        for (InetAddress address : addresses) {

            System.out.println(
                address.getHostAddress()
            );

        }

    }
}
```

### Example: getLoopbackAddress()

A loopback address is used by a computer to communicate with itself.

Common loopback addresses:

- IPv4: 127.0.0.1
- IPv6: ::1

```java
import java.net.*;

public class LoopbackExample {

    public static void main(String[] args) {

        InetAddress address =
            InetAddress.getLoopbackAddress();

        System.out.println(address);

    }
}
```

---

## Instance Methods of InetAddress

Instance methods are methods that are called using an object of a class.

The `InetAddress` class provides several instance methods to retrieve information about an IP address.

### Important Instance Methods

| Method                   | Description                                  |
| ------------------------ | -------------------------------------------- |
| getHostName()            | Returns hostname                             |
| getHostAddress()         | Returns IP address as a string               |
| getCanonicalHostName()   | Returns canonical hostname, if resolved      |
| isReachable(int timeout) | Tests reachability within a timeout          |
| isLoopbackAddress()      | Checks whether address is loopback           |
| isSiteLocalAddress()     | Checks whether address is private/site-local |
| isMulticastAddress()     | Checks whether address is multicast          |
| equals(Object obj)       | Compares two addresses                       |

### Example Program

```java
import java.net.*;

public class InetAddressMethods {

    public static void main(String[] args)
            throws Exception {

        InetAddress address =
            InetAddress.getByName("localhost");

        System.out.println("Host Name: "
            + address.getHostName());

        System.out.println("Host Address: "
            + address.getHostAddress());

        System.out.println("Canonical Name: "
            + address.getCanonicalHostName());

        System.out.println("Loopback: "
            + address.isLoopbackAddress());

        System.out.println("Site Local: "
            + address.isSiteLocalAddress());

        System.out.println("Reachable: "
            + address.isReachable(3000));

    }
}
```

Possible output:

```text
Host Name: localhost
Host Address: 127.0.0.1
Canonical Name: localhost
Loopback: true
Site Local: false
Reachable: true
```

**Example:**

```java
InetAddress address =
    InetAddress.getByName("localhost");

String ip = address.getHostAddress();
```

Here, `getByName()` is a factory method, and `getHostAddress()` is an instance method.

---

## TCP/IP Protocol

TCP/IP stands for Transmission Control Protocol/Internet Protocol.

It is a collection of communication protocols used to connect computers and exchange information over networks.

TCP/IP is the foundation of the Internet.

### TCP/IP Protocol Suite

The TCP/IP model is commonly explained using four layers.

| Layer          | Responsibility                            | Examples             |
| -------------- | ----------------------------------------- | -------------------- |
| Application    | Provides network services to applications | HTTP, FTP, DNS, SMTP |
| Transport      | End-to-end communication                  | TCP, UDP             |
| Internet       | Logical addressing and routing            | IP, ICMP             |
| Network Access | Transmission over physical/local network  | Ethernet, Wi-Fi      |

### TCP (Transmission Control Protocol)

TCP is a connection-oriented transport protocol.

Before data transfer, a connection is established between the sender and receiver.

Features:

1. Connection-oriented communication.
2. Reliable data delivery.
3. Error detection.
4. Data sequencing.
5. Retransmission of lost segments.
6. Flow control.
7. Congestion control.

Examples:

- HTTP/1.1 and HTTP/2 over TCP.
- FTP.
- SMTP.
- SSH.

### UDP (User Datagram Protocol)

UDP is a connectionless transport protocol.

It sends independent packets called datagrams without establishing a connection first.

Features:

1. Connectionless communication.
2. No guarantee of delivery.
3. No guarantee of packet ordering.
4. Low protocol overhead.
5. No built-in retransmission.
6. Suitable for real-time communication.

Examples:

- DNS queries.
- Online gaming.
- Voice and video communication.
- Real-time streaming.

### TCP vs UDP

| TCP                                  | UDP                                    |
| ------------------------------------ | -------------------------------------- |
| Connection-oriented                  | Connectionless                         |
| Reliable delivery                    | Delivery not guaranteed                |
| Maintains sequence                   | No built-in sequencing                 |
| Retransmission supported             | No built-in retransmission             |
| Higher protocol overhead             | Lower protocol overhead                |
| Uses Socket and ServerSocket in Java | Uses DatagramSocket and DatagramPacket |
| Examples: HTTP/2, FTP                | Examples: DNS, real-time media         |

## 6. TCP/IP Client Sockets

A socket is an endpoint of communication between two computers over a network.

In Java, the `Socket` class represents a TCP client socket.

It is used to establish a connection with a server.

Import statement:

```java
import java.net.Socket;
```

### Working of TCP Client-Server Communication

```text
        CLIENT                         SERVER
           |                              |
           |                              |
           |---- Connection Request ----->|
           |                              |
           |<--- Connection Accepted -----|
           |                              |
           |                              |
           |------ Send Data ------------>|
           |                              |
           |<----- Receive Response ------|
           |                              |
           |------ Close Connection ----->|
```

### Important Socket Methods

| Method            | Description                         |
| ----------------- | ----------------------------------- |
| getInputStream()  | Receives data from server           |
| getOutputStream() | Sends data to server                |
| getInetAddress()  | Returns server IP address           |
| getPort()         | Returns server port                 |
| getLocalPort()    | Returns client local port           |
| close()           | Closes socket connection            |
| isConnected()     | Checks whether socket was connected |

### TCP Client Program

The following program connects to a server running on localhost at port 5000.

```java
import java.net.*;
import java.io.*;

public class TCPClient {

    public static void main(String[] args) {

        try {

            Socket socket =
                new Socket("localhost", 5000);

            PrintWriter output =
                new PrintWriter(
                    socket.getOutputStream(), true
                );

            BufferedReader input =
                new BufferedReader(
                    new InputStreamReader(
                        socket.getInputStream()
                    )
                );

            output.println("Hello Server");

            String response = input.readLine();

            System.out.println("Server Response: "
                + response);

            socket.close();

        } catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }
}
```

Explanation:

1. A Socket object establishes a connection with the server.
2. `getOutputStream()` sends data.
3. `getInputStream()` receives data.
4. `PrintWriter` writes text.
5. `BufferedReader` reads text.
6. `close()` releases the connection.

The server must be running before executing this client program.

---

## URL (Uniform Resource Locator)

URL stands for Uniform Resource Locator.

It is an address used to locate a resource on the Internet or another network.

Example:

```text
https://www.example.com:443/products?id=101#details
```

### Components of URL

A URL contains different components.

```text
https://www.example.com:443/products?id=101#details
  |            |          |       |         |
Protocol      Host       Port    Path      Fragment
                           |
                         Query
```

More precisely:

| Component       | Value           | Description                 |
| --------------- | --------------- | --------------------------- |
| Protocol/Scheme | https           | Communication protocol      |
| Host            | www.example.com | Server hostname             |
| Port            | 443             | Server port                 |
| Path            | /products       | Resource path               |
| Query           | id=101          | Additional parameters       |
| Fragment        | details         | Resource section identifier |

### URL Class in Java

The `URL` class represents a Uniform Resource Locator.

It is available in the `java.net` package.

```java
import java.net.URL;
```

### Creating URL Objects

```java
URL url = new URL("https://www.example.com");
```

Modern Java versions also provide URI-based APIs, and URL creation through URI is generally preferred in newer code.

### Important URL Methods

| Method           | Description                   |
| ---------------- | ----------------------------- |
| getProtocol()    | Returns protocol              |
| getHost()        | Returns hostname              |
| getPort()        | Returns explicit port, or -1  |
| getDefaultPort() | Returns default protocol port |
| getPath()        | Returns path                  |
| getQuery()       | Returns query string          |
| getFile()        | Returns path and query        |
| getRef()         | Returns fragment              |
| openConnection() | Opens a connection to the URL |

### URL Example Program

```java
import java.net.*;

public class URLExample {

    public static void main(String[] args)
            throws Exception {

        URL url = new URL(
            "https://www.example.com:443/products?id=101#details"
        );

        System.out.println("Protocol: "
            + url.getProtocol());

        System.out.println("Host: "
            + url.getHost());

        System.out.println("Port: "
            + url.getPort());

        System.out.println("Default Port: "
            + url.getDefaultPort());

        System.out.println("Path: "
            + url.getPath());

        System.out.println("Query: "
            + url.getQuery());

        System.out.println("Fragment: "
            + url.getRef());

    }

}
```

Output:

```text
Protocol: https
Host: www.example.com
Port: 443
Default Port: 443
Path: /products
Query: id=101
Fragment: details
```

---

## URLConnection Class

`URLConnection` is an abstract class in the `java.net` package.

It represents a communication link between an application and a resource identified by a URL.

It is used to retrieve information from a resource or send data to it.

### Difference Between URL and URLConnection

| URL                                    | URLConnection                                     |
| -------------------------------------- | ------------------------------------------------- |
| Represents a resource address          | Represents a communication connection             |
| Identifies where a resource is located | Provides methods to communicate with the resource |
| Used to extract URL components         | Used to read or write resource data               |
| Example: URL object                    | Example: URLConnection object                     |

### Important Methods

| Method                 | Description                |
| ---------------------- | -------------------------- |
| openConnection()       | Opens connection           |
| connect()              | Establishes the connection |
| getInputStream()       | Reads data                 |
| getOutputStream()      | Writes data                |
| getContentType()       | Returns content type       |
| getContentLengthLong() | Returns content length     |
| getDate()              | Returns resource date      |
| setConnectTimeout()    | Sets connection timeout    |
| setReadTimeout()       | Sets read timeout          |

### URLConnection Example

```java
import java.net.*;
import java.io.*;

public class URLConnectionExample {

    public static void main(String[] args) {

        try {

            URL url =
                new URL("https://www.example.com");

            URLConnection connection =
                url.openConnection();

            connection.setConnectTimeout(5000);

            connection.setReadTimeout(5000);

            connection.connect();

            System.out.println("Content Type: "
                + connection.getContentType());

            System.out.println("Content Length: "
                + connection.getContentLengthLong());

            BufferedReader reader =
                new BufferedReader(
                    new InputStreamReader(
                        connection.getInputStream()
                    )
                );

            String line;

            while ((line = reader.readLine()) != null) {

                System.out.println(line);

            }

            reader.close();

        } catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }

}
```

Explanation:

1. Create a URL object.
2. Open a connection using `openConnection()`.
3. Configure connection and read timeouts.
4. Establish communication using `connect()`.
5. Read resource data using `getInputStream()`.
6. Display the received data.

Note: This example requires Internet connectivity. For HTTP-specific status codes and response headers, `HttpURLConnection` or Java's modern `HttpClient` API is more appropriate.

---

## TCP/IP Server Sockets

A server socket waits for incoming connection requests from clients.

In Java, the `ServerSocket` class is used to create a TCP server.

It listens on a particular port and accepts client connections.

Import statement:

```java
import java.net.ServerSocket;
```

### Working of ServerSocket

```text
             SERVER
                |
                |
       Create ServerSocket
                |
                |
          Bind Port 5000
                |
                |
             Listen
                |
                |
             accept()
                |
                |
        Accept Client Request
                |
                |
          Data Exchange
                |
                |
        Close Client Socket
```

### Important ServerSocket Methods

| Method         | Description                               |
| -------------- | ----------------------------------------- |
| accept()       | Waits for and accepts a client connection |
| close()        | Closes server socket                      |
| getLocalPort() | Returns server port                       |
| isClosed()     | Checks whether socket is closed           |
| setSoTimeout() | Sets timeout for accept()                 |

### TCP Server Program

```java
import java.net.*;
import java.io.*;

public class TCPServer {

    public static void main(String[] args) {

        try {

            ServerSocket server =
                new ServerSocket(5000);

            System.out.println(
                "Server is waiting for client..."
            );

            Socket socket = server.accept();

            System.out.println(
                "Client connected"
            );

            BufferedReader input =
                new BufferedReader(
                    new InputStreamReader(
                        socket.getInputStream()
                    )
                );

            PrintWriter output =
                new PrintWriter(
                    socket.getOutputStream(), true
                );

            String message = input.readLine();

            System.out.println(
                "Client Message: " + message
            );

            output.println("Hello Client");

            socket.close();

            server.close();

        } catch (IOException e) {

            System.out.println(e.getMessage());

        }

    }

}
```

### Execution of Client-Server Program

Create two separate Java files:

1. TCPServer.java
2. TCPClient.java

Execution steps:

Step 1: Compile both programs.

```bash
javac TCPServer.java
javac TCPClient.java
```

Step 2: Start the server.

```bash
java TCPServer
```

Output:

```text
Server is waiting for client...
```

Step 3: Open another terminal and execute the client.

```bash
java TCPClient
```

Client output:

```text
Server Response: Hello Client
```

Server output:

```text
Server is waiting for client...
Client connected
Client Message: Hello Server
```

Important: Start the server before starting the client because the client requires an active server listening on port 5000.

### Multiple Clients

A basic server using `accept()` handles clients sequentially.

For multiple simultaneous clients, Java servers commonly create a separate thread or use an executor service to handle each accepted connection.

---

## Datagram Communication

Datagram communication is a connectionless communication technique.

Java provides the following classes for UDP communication:

1. DatagramSocket
2. DatagramPacket

These classes are available in the `java.net` package.

### DatagramSocket

`DatagramSocket` is used to send and receive UDP packets.

Unlike TCP sockets, it does not establish a connection through a three-way handshake.

### DatagramPacket

`DatagramPacket` represents a packet of data that is transmitted through a UDP network.

It contains:

- Data
- Data length
- Destination IP address
- Destination port number (for sending)

### Working of Datagram Communication

```text
          SENDER                         RECEIVER
             |                               |
             |                               |
      Create DatagramSocket           Create DatagramSocket
             |                               |
      Create DatagramPacket            Create Packet Buffer
             |                               |
             |                               |
       send(packet)                    receive(packet)
             |                               |
             |-------- UDP Packet ---------->|
             |                               |
             |                         Extract Data
             |                               |
             |                         Display Message
```

### Important DatagramSocket Methods

| Method         | Description              |
| -------------- | ------------------------ |
| send()         | Sends datagram packet    |
| receive()      | Receives datagram packet |
| close()        | Closes socket            |
| getLocalPort() | Returns local port       |
| setSoTimeout() | Sets receive timeout     |

### Important DatagramPacket Methods

| Method       | Description                           |
| ------------ | ------------------------------------- |
| getData()    | Returns packet data                   |
| getLength()  | Returns actual data length            |
| getAddress() | Returns sender/destination IP address |
| getPort()    | Returns sender/destination port       |

### UDP Receiver Program

The receiver must be started before the sender.

```java
import java.net.*;

public class UDPReceiver {

    public static void main(String[] args) {

        try {

            DatagramSocket socket =
                new DatagramSocket(5001);

            byte[] buffer = new byte[1024];

            DatagramPacket packet =
                new DatagramPacket(
                    buffer, buffer.length
                );

            System.out.println(
                "Receiver waiting for message..."
            );

            socket.receive(packet);

            String message = new String(
                packet.getData(),
                0,
                packet.getLength()
            );

            System.out.println(
                "Received: " + message
            );

            socket.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}
```

### UDP Sender Program

```java
import java.net.*;

public class UDPSender {

    public static void main(String[] args) {

        try {

            DatagramSocket socket =
                new DatagramSocket();

            String message =
                "Hello UDP Receiver";

            byte[] data = message.getBytes();

            InetAddress address =
                InetAddress.getByName("localhost");

            DatagramPacket packet =
                new DatagramPacket(
                    data,
                    data.length,
                    address,
                    5001
                );

            socket.send(packet);

            System.out.println(
                "Message sent successfully"
            );

            socket.close();

        } catch (Exception e) {

            System.out.println(e.getMessage());

        }

    }

}
```

### Execution Steps

Step 1: Compile both programs.

```bash
javac UDPReceiver.java
javac UDPSender.java
```

Step 2: Start the receiver.

```bash
java UDPReceiver
```

Output:

```text
Receiver waiting for message...
```

Step 3: Open another terminal and start the sender.

```bash
java UDPSender
```

Sender output:

```text
Message sent successfully
```

Receiver output:

```text
Receiver waiting for message...
Received: Hello UDP Receiver
```

### Advantages of Datagram Communication

1. No connection establishment required.
2. Low communication overhead.
3. Faster for many real-time communication scenarios.
4. Suitable for broadcasting and multicast communication.
5. Useful for short messages and real-time applications.

### Limitations of Datagram Communication

1. Delivery is not guaranteed.
2. Packets may arrive out of order.
3. Packets may be duplicated.
4. No built-in retransmission mechanism.
5. Applications requiring reliability must implement it separately.

---

# IMPORTANT COMPARISON TABLES

## TCP Socket vs UDP Datagram

| TCP Socket                                  | UDP Datagram                         |
| ------------------------------------------- | ------------------------------------ |
| Connection-oriented                         | Connectionless                       |
| Uses Socket                                 | Uses DatagramSocket                  |
| Server uses ServerSocket                    | No ServerSocket required             |
| Reliable communication                      | Delivery not guaranteed              |
| Stream-based                                | Packet-based                         |
| Connection established before data exchange | No connection establishment required |
| Suitable for reliable file transfer         | Suitable for real-time communication |

## Socket vs ServerSocket

| Socket                                      | ServerSocket                     |
| ------------------------------------------- | -------------------------------- |
| Used by TCP clients                         | Used by TCP servers              |
| Initiates a connection                      | Accepts incoming connections     |
| Communicates with server                    | Listens for clients              |
| Uses getInputStream() and getOutputStream() | Uses accept() to obtain a Socket |

## URL vs InetAddress

| URL                                        | InetAddress                              |
| ------------------------------------------ | ---------------------------------------- |
| Represents a resource locator              | Represents an IP address                 |
| Identifies a resource                      | Identifies a network host/address        |
| Contains protocol, host, path, query, etc. | Provides host and IP address information |
| Example: https://example.com               | Example: 192.168.1.10                    |

---

# PRACTICAL PROGRAMMING EXERCISES

## JavaScript Exercises

1. Write a JavaScript program to check whether a number is even or odd.
2. Create a student registration form and validate all fields.
3. Write a function to calculate the factorial of a number.
4. Create a JavaScript object representing an employee and display its properties.
5. Create a webpage that changes the background color when a button is clicked.
6. Write a JavaScript program to demonstrate different looping statements.
7. Create a webpage that retrieves student details using AJAX.
8. Create a simple calculator using JavaScript functions.

## Java Networking Exercises

1. Write a Java program to display the local hostname and IP address using InetAddress.
2. Write a Java program to retrieve all IP addresses associated with a hostname.
3. Write a Java program to check whether an IP address is a loopback address.
4. Write a Java program to display different components of a URL.
5. Write a Java program to retrieve webpage content using URLConnection.
6. Implement TCP client-server communication to exchange messages.
7. Implement a TCP server that receives two numbers and returns their sum.
8. Implement UDP communication between two Java programs.
9. Modify the TCP server to support multiple clients using threads.
10. Develop a simple client-server chat application using TCP sockets.

---

# IMPORTANT EXAMINATION QUESTIONS

## Short Answer Questions

1. Define JavaScript and explain its features.
2. What is DOM?
3. Differentiate between innerHTML and textContent.
4. What is form validation?
5. Differentiate between var, let, and const.
6. Define callback function.
7. What is a JavaScript object?
8. What is AJAX?
9. Explain the XMLHttpRequest object.
10. Define IP address.
11. Differentiate between IPv4 and IPv6.
12. What is InetAddress?
13. What are factory methods?
14. Differentiate between TCP and UDP.
15. What is a socket?
16. Define URL.
17. What is URLConnection?
18. What is ServerSocket?
19. Define DatagramSocket.
20. What is a port number?

## Long Answer Questions

1. Explain JavaScript features and different methods of including JavaScript in HTML.
2. Explain DOM with a suitable diagram and JavaScript program.
3. Explain JavaScript forms and form validation with an example.
4. Explain different JavaScript statements with examples.
5. Explain JavaScript functions and their types with suitable examples.
6. Explain JavaScript objects and different ways of creating objects.
7. Explain AJAX architecture, working, advantages, and limitations.
8. Explain the InetAddress class, its factory methods, and instance methods with suitable Java programs.
9. Explain TCP/IP architecture and differentiate between TCP and UDP.
10. Explain TCP client-server communication using Socket and ServerSocket with suitable Java programs.
11. Explain the URL class and its methods with a suitable Java program.
12. Explain URLConnection and demonstrate how to retrieve data from a URL.
13. Explain datagram communication using DatagramSocket and DatagramPacket with suitable Java programs.
14. Compare TCP socket communication and UDP datagram communication.
