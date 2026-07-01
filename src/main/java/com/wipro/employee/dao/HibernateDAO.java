package com.wipro.employee.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.wipro.employee.entity.Employee;

public class HibernateDAO {

    // Create SessionFactory only once
    private static SessionFactory sessionFactory;

    static {
        try {
            sessionFactory = new Configuration()
                    .configure("hiber.cfg.xml")
                    .buildSessionFactory();
        } catch (Throwable ex) {
            System.err.println("SessionFactory creation failed.");
            ex.printStackTrace();
            throw new ExceptionInInitializerError(ex);
        }
    }

    // Insert Employee
    public void insertEmployee(Employee employee) {

        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            session.save(employee);

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }
    }

    // Update Employee
    public void updateEmployee(Employee employee) {

        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            Employee emp = session.get(Employee.class, employee.getEmpId());

            if (emp != null) {

                emp.setName(employee.getName());
                emp.setDept(employee.getDept());
                emp.setDesignation(employee.getDesignation());
                emp.setSalary(employee.getSalary());

                session.update(emp);

            } else {

                System.out.println("Employee not found.");

            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }

    }

    // Delete Employee
    public void deleteEmployee(Employee employee) {

        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {

            transaction = session.beginTransaction();

            Employee emp = session.get(Employee.class, employee.getEmpId());

            if (emp != null) {

                session.delete(emp);

            } else {

                System.out.println("Employee not found.");

            }

            transaction.commit();

        } catch (Exception e) {

            if (transaction != null) {
                transaction.rollback();
            }

            e.printStackTrace();

        } finally {

            session.close();

        }

    }

    // Fetch Employee By Id
    public Employee fetchEmployeeById(int i) {

        Session session = sessionFactory.openSession();

        Employee employee = null;

        try {

            employee = session.get(Employee.class, i);

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            session.close();

        }

        return employee;

    }

    // Fetch All Employees
    @SuppressWarnings("unchecked")
    public List<Employee> fetchAllEmployee() {

        Session session = sessionFactory.openSession();

        List<Employee> employeeList = null;

        try {

            employeeList = session.createQuery("from Employee").list();

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            session.close();

        }

        return employeeList;

    }

    // Close SessionFactory
    public void closeFactory() {

        if (sessionFactory != null) {
            sessionFactory.close();
        }

    }

}