package com.ems.servlet;

import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.RequestDispatcher;

import com.ems.entity.Employee;
import com.ems.dao.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.query.Query;

@WebServlet("/ViewDept30EmployeesServlet")   // ← Simple name for easy access
public class ViewDept30EmployeesServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Employee> query = session.createQuery("FROM Employee WHERE department.id = 1", Employee.class);
        List<Employee> employees = query.list();
        session.close();
        
        request.setAttribute("dept30Employees", employees);
        RequestDispatcher rd = request.getRequestDispatcher("viewDept30Employees.jsp");
        rd.forward(request, response);
    }
}