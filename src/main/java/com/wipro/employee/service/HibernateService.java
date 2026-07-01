package com.wipro.employee.service;

import java.util.List;

import com.wipro.employee.dao.HibernateDAO;
import com.wipro.employee.entity.Employee;

public class HibernateService {

    HibernateDAO dao = new HibernateDAO();

    public void insertEmployee(Employee emp) {
        dao.insertEmployee(emp);
    }

    public void updateEmployee(Employee emp) {
        dao.updateEmployee(emp);
    }

    public void deleteEmployee(Employee emp) {
        dao.deleteEmployee(emp);
    }

    public Employee fetchEmployeeById(int empId) {
        return dao.fetchEmployeeById(empId);
    }

    public List<Employee> fetchAllEmployee() {
        return dao.fetchAllEmployee();
    }
}