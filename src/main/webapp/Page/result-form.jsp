<%@ page import="iuh.fit.se.model.Student" %><%--
  Created by IntelliJ IDEA.
  User: Student
  Date: 9/7/2025
  Time: 2:12 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Result Submit</title>
    <meta charset="UTF-8">

</head>
<body>
<%
    Student student = (Student) request.getAttribute("student");
%>

<h2>Registration Result</h2>
<h3>Student Information</h3>
<h2>Registration Result</h2>
<p>First name: <%= student.getFirstName() %></p>
<p>Last name: <%= student.getLastName() %></p>
<p>Email: <%= student.getEmail() %></p>
<p>Gender: <%= student.getGender() %></p>
<p>Date of Birth: <%= student.getDateOfBirth() %></p>

</body>
</html>
