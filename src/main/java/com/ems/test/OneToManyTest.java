package com.ems.test;

import com.ems.entity.*;
import com.ems.dao.HibernateUtil;
import org.hibernate.*;
import java.util.*;

public class OneToManyTest {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();

        Department dept = new Department();
        dept.setName("IT");

        Employee e1 = new Employee();
        e1.setEmpName("neha");
        e1.setDepartment(dept);

        Employee e2 = new Employee();
        e2.setEmpName("Ajay");
        e2.setDepartment(dept);

        List<Employee> empList = new ArrayList<>();
        empList.add(e1);
        empList.add(e2);
        dept.setEmployees(empList);

        session.save(dept);
        tx.commit();
        session.close();

        System.out.println("Records Inserted Successfully!");
        HibernateUtil.shutdown();
    }
}