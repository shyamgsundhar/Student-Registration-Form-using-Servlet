<%@ page import="java.util.ArrayList" %>
<%@ page import="org.example.studentregistrationform.StudentModel" %>

<html>
<head>
    <title>StudentModel List</title>
</head>

<body>

<h2>Registered StudentModels</h2>

<table border="1">
    <tr>
        <th>Name</th>
        <th>Roll No</th>
        <th>Course</th>
    </tr>

    <%
        ArrayList<StudentModel> list = (ArrayList<StudentModel>)request.getAttribute("studentList");

        for(StudentModel s : list){
    %>

    <tr>
        <td><%= s.getName() %></td>
        <td><%= s.getRollno() %></td>
        <td><%= s.getCourse() %></td>
    </tr>

    <%
        }
    %>

</table>

<br>
<a href="index.jsp">Add Another StudentModel</a>

</body>
</html>