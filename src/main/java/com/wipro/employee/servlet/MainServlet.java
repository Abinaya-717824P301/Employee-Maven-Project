package com.wipro.employee.servlet;

import java.io.IOException;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.employee.entity.Employee;
import com.wipro.employee.service.HibernateService;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    HibernateService service = new HibernateService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String option = request.getParameter("operation");

        if ("insert".equals(option)) {

            Employee emp = new Employee();

            emp.setName(request.getParameter("name"));
            emp.setDept(request.getParameter("dept"));
            emp.setDesignation(request.getParameter("design"));
            emp.setSalary(request.getParameter("salary"));

            service.insertEmployee(emp);

            response.sendRedirect("success.html");
        }

        else if ("update".equals(option)) {

            Employee emp = new Employee();

            emp.setEmpId(Integer.parseInt(request.getParameter("empId")));
            emp.setName(request.getParameter("name"));
            emp.setDept(request.getParameter("dept"));
            emp.setDesignation(request.getParameter("design"));
            emp.setSalary(request.getParameter("salary"));

            service.updateEmployee(emp);

            response.sendRedirect("update.html");
        }

        else if ("delete".equals(option)) {

            Employee emp = new Employee();

            emp.setEmpId(Integer.parseInt(request.getParameter("empId")));

            service.deleteEmployee(emp);

            response.sendRedirect("delete.html");
        }

        else if ("fetchById".equals(option)) {

            int empId = Integer.parseInt(request.getParameter("empId"));

            Employee emp = service.fetchEmployeeById(empId);

            request.setAttribute("fetch", emp);

            RequestDispatcher rd = request.getRequestDispatcher("fetch.jsp");
            rd.forward(request, response);
        }

        else if ("fetchAll".equals(option)) {

            List<Employee> list = service.fetchAllEmployee();

            request.setAttribute("fetchAll", list);

            RequestDispatcher rd = request.getRequestDispatcher("fetchAll.jsp");
            rd.forward(request, response);
        }

    }
}