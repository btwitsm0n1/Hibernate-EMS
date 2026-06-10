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

@WebServlet("/ViewAllEmployeesServlet")
public class ViewAllEmployeesServlet extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Query<Employee> query = session.createQuery("FROM Employee", Employee.class);
        List<Employee> employees = query.list();
        session.close();
        
        request.setAttribute("employees", employees);
        RequestDispatcher rd = request.getRequestDispatcher("viewEmployees.jsp");
        rd.forward(request, response);
    }
}