package in.main.service;

import in.main.model.Employee;

import java.util.List;

public interface EmployeeService {

    public Employee createEmployee(Employee employee);
    public Employee updateEmployee(Employee employee, Integer id);
    public Employee getEmployee(Integer id);
    public List<Employee> getAllEmployee();
    public void deleteEmployee(Integer id);
    public Boolean isEmployeeExists(Integer id);

    //cool
    //ok boss
}
