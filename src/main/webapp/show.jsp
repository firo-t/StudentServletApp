<%@ page import="java.util.List" %>
<%
    List<String[]> students =
        (List<String[]>) request.getAttribute("students");
%>

<!DOCTYPE html>
<html>
<head>
    <title>All Students</title>
</head>
<body>

<h2>Registered Students</h2>

<table border="1" cellpadding="5">
    <tr>
        <th>Name</th>
        <th>Email</th>
        <th>Year</th>
    </tr>

    <% if (students != null) {
        for (String[] s : students) { %>
            <tr>
                <td><%= s[0] %></td>
                <td><%= s[1] %></td>
                <td><%= s[2] %></td>
            </tr>
    <%  }
       } %>
</table>

<br>
<a href="index.jsp">Add New Student</a>

</body>
</html>
