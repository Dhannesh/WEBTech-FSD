<html>
  <head>
    <title>Welcome Page</title>
  </head>
  <body>
  <jsp:include page="header.jsp"/>
  <h1>Welcome to Java Server Pages</h1>
  <%
  String name = request.getParameter("username");
  String type = "Working Professional";
  String course = "B.Tech";
  %>
  <h1>Welcome <%= name %> </h1>
  <h2>Type <%= type %> </h2>
  <p> Course: <%= course %> </p>
  <h3>Current Date: <%= new java.util.Date() %></h3>

  <h2> Table of 5</h2>
  <%
    for(int i=1; i<=10; i++) {
   %>
   <h4> <%= i*5 %> </h4>

   <%
   }
   %>

   <jsp:include page="footer.jsp"/>
  </body>
</html>