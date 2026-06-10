package com.ems.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.entity.Employee;
import com.ems.entity.Department;
import com.ems.dao.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

@WebServlet("/AddEmployeeServlet")
public class AddEmployeeServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String empName = request.getParameter("empName");
        int deptId = Integer.parseInt(request.getParameter("deptId"));
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        
        Department dept = session.get(Department.class, deptId);
        if(dept == null) {
            response.getWriter().println("<h3 style='color:red'>Department not found!</h3>");
            response.getWriter().println("<a href='addEmployee.jsp'>Try Again</a>");
            return;
        }
        
        Employee emp = new Employee();
        emp.setEmpName(empName);
        emp.setDepartment(dept);
        
        session.save(emp);
        tx.commit();
        session.close();
        
        response.setContentType("text/html");
        response.getWriter().println("<h3 style='color:green'>Employee added successfully!</h3>");
        response.getWriter().println("<a href='index.jsp'>Go Back</a>");
    }
}