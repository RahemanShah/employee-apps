package in.main.serviceimpl;

import in.main.exception.ExceptionData;
import in.main.model.Employee;
import in.main.repo.EmployeeRepository;
import in.main.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    @Autowired
    private EmployeeRepository empRepo;

    @Override
    public Employee createEmployee(Employee employee) {

        Employee employeeObj = new Employee();
        employeeObj.setAddress(employee.getAddress());
        employeeObj.setName(employee.getName());

        return empRepo.save(employeeObj);
    }

    @Override
    public Employee updateEmployee(Employee employee, Integer id) {

        try {
            Employee existingEmployee =
                     empRepo.findById(id).orElseThrow(
                          ()-> new ExceptionData("Unable find id: "+id));

            existingEmployee.setName(employee.getName());
            existingEmployee.setAddress(employee.getAddress());

            Employee save = empRepo.save(existingEmployee);
            return save;

        } catch (ExceptionData e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Employee getEmployee(Integer id) {
       try{
           Employee employee =
                    empRepo.findById(id).orElseThrow(
                            () -> new ExceptionData("unable to find: " + id));
           return employee;

       }catch (ExceptionData ex){
           throw new RuntimeException(ex);
       }

    }

    @Override
    public List<Employee> getAllEmployee() {
        return empRepo.findAll();
    }

    @Override
    public void deleteEmployee(Integer id) {
       try{
           Employee existingEmployee = empRepo.findById(id)
                   .orElseThrow(() -> new ExceptionData("Employee not found with id: " + id));
           empRepo.delete(existingEmployee);
       }
       catch (ExceptionData exe){
           throw new RuntimeException(exe);
       }
    }

    @Override
    public Boolean isEmployeeExists(Integer id) {
        return null;
    }
}
