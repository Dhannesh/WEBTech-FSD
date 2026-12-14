<html>
  <head>
    <title>Student Details</title>
  </head>
  <body>
    <h2>Student Details</h2>
    <%
        String name = request.getParameter("studentName");
        String roll = request.getParameter("rollNumber");
    %>
    Name: <%= name %>
    <br/>
    Roll Number: <%= roll %>
  </body>
</html>
