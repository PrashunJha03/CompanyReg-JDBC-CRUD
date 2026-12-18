<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.company.Employee" %>

<!DOCTYPE html>
<html>

<head>
    <title>View Employees</title>

    <style>
        body {
            font-family: Arial;
            background-color: #f2f2f2;
        }

        .container {
            width: 85%;
            margin: 40px auto;
            background: white;
            padding: 25px;
            border-radius: 8px;
        }

        h2 {
            text-align: center;
        }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            border: 1px solid #ddd;
            padding: 12px;
            text-align: center;
        }

        th {
            background-color: #007bff;
            color: white;
        }

        a {
            display: inline-block;
            margin: 5px;
        }
    </style>
</head>

<body>

<div class="container">

    <h2>Registered Employees</h2>

    <%
        List<Employee> employees =
            (List<Employee>) request.getAttribute("employeeList");

        Employee editEmployee =
            (Employee) request.getAttribute("editEmployee");
    %>


    <!-- UPDATE FORM -->

    <%
        if (editEmployee != null) {
    %>

    <h2>Update Employee Details</h2>

    <form action="registration" method="post">

        <input type="hidden" name="action" value="update">

        <input type="hidden" name="id"
               value="<%= editEmployee.getId() %>">

        Name:
        <input type="text" name="name"
               value="<%= editEmployee.getName() %>" required>
        <br><br>

        Gender:

        <input type="radio" name="gender" value="Male"
            <%= "Male".equals(editEmployee.getGender()) ? "checked" : "" %>>
        Male

        <input type="radio" name="gender" value="Female"
            <%= "Female".equals(editEmployee.getGender()) ? "checked" : "" %>>
        Female

        <br><br>

        Department:
        <input type="text" name="dept"
               value="<%= editEmployee.getDept() %>" required>
        <br><br>

        Email:
        <input type="email" name="email"
               value="<%= editEmployee.getEmail() %>" required>
        <br><br>

        <input type="submit" value="Update Employee">

    </form>

    <a href="registration">Cancel</a>


    <%
        } else {
    %>


    <!-- EMPLOYEE DISPLAY TABLE -->

    <table>

        <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Gender</th>
            <th>Department</th>
            <th>Email</th>
            <th>Action</th>
        </tr>

        <%
            if (employees != null && !employees.isEmpty()) {

                for (Employee e : employees) {
        %>

        <tr>

            <td><%= e.getId() %></td>
            <td><%= e.getName() %></td>
            <td><%= e.getGender() %></td>
            <td><%= e.getDept() %></td>
            <td><%= e.getEmail() %></td>

            <td>

                <a href="registration?action=edit&id=<%= e.getId() %>">
                    Edit
                </a>

                |

                <form action="registration" method="post"
                      style="display:inline;">

                    <input type="hidden" name="action" value="delete">

                    <input type="hidden" name="id"
                           value="<%= e.getId() %>">

                    <button type="submit"
                        onclick="return confirm('Are you sure you want to delete?')">
                        Delete
                    </button>

                </form>

            </td>

        </tr>

        <%
                }

            } else {
        %>

        <tr>
            <td colspan="6">No employee records found</td>
        </tr>

        <%
            }
        %>

    </table>

    <a href="register.html">Back to Registration</a>

    <%
        }
    %>

</div>

</body>
</html>
