package com.ems.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.ems.entity.Department;
import com.ems.dao.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.Transaction;

@WebServlet("/AddDepartmentServlet")
public class AddDepartmentServlet extends HttpServlet {
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String deptName = request.getParameter("deptName");
        
        Department dept = new Department();
        dept.setName(deptName);
        
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        session.save(dept);
        tx.commit();
        session.close();
        
        response.setContentType("text/html");
        response.getWriter().println("<h3 style='color:green'>Department added successfully!</h3>");
        response.getWriter().println("<a href='index.jsp'>Go Back</a>");
    }
}