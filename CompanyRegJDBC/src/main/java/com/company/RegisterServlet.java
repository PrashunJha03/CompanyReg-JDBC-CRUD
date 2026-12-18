package com.company;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/registration")
public class RegisterServlet extends HttpServlet {

    private EmployeeDAO dao = new EmployeeDAO();

    // POST: INSERT, UPDATE and DELETE

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
                          throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");

        // UPDATE operation
        if ("update".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            String name = request.getParameter("name");
            String gender = request.getParameter("gender");
            String dept = request.getParameter("dept");
            String email = request.getParameter("email");

            Employee e = new Employee(id, name, gender, dept, email);

            boolean status = dao.updateEmployee(e);

            if (status) {
                response.sendRedirect("registration");
            } else {
                response.getWriter().println("Update Failed");
            }

            return;
        }

        // DELETE operation
        if ("delete".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            boolean status = dao.deleteEmployee(id);

            if (status) {
                response.sendRedirect("registration");
            } else {
                response.getWriter().println("Delete Failed");
            }

            return;
        }

        // INSERT operation (default)

        String name = request.getParameter("name");
        String gender = request.getParameter("gender");
        String dept = request.getParameter("dept");
        String email = request.getParameter("email");

        Employee e = new Employee(name, gender, dept, email);

        boolean status = dao.insertEmployee(e);

        if (status) {

            request.setAttribute(
                "msg",
                "Employee Registered Successfully!"
            );

            request.getRequestDispatcher("success.jsp")
                   .forward(request, response);

        } else {

            response.getWriter().println("Registration Failed");
        }
    }


    // GET: VIEW EMPLOYEES AND LOAD EDIT FORM

    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws ServletException, IOException {

        String action = request.getParameter("action");

        // Load employee details for editing
        if ("edit".equals(action)) {

            int id = Integer.parseInt(request.getParameter("id"));

            Employee e = dao.getEmployeeById(id);

            request.setAttribute("editEmployee", e);

            request.getRequestDispatcher("viewEmployees.jsp")
                   .forward(request, response);

            return;
        }

        // Display all employees

        List<Employee> employees = dao.getAllEmployee();

        request.setAttribute("employeeList", employees);

        request.getRequestDispatcher("viewEmployees.jsp")
               .forward(request, response);
    }
}
