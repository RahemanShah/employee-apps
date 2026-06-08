package in.main.rest;

import in.main.exception.ExceptionData;
import in.main.model.Employee;
import in.main.service.EmployeeService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/app/slk")
public class EmployeeRest {

    @Autowired
    private EmployeeService empService;

    @PostMapping
    public ResponseEntity<Employee> creatEmployee(@RequestBody Employee employee){
        Employee employee1 = empService.createEmployee(employee);
        log.info("passing, {}"+employee1);
        return new ResponseEntity<Employee>(employee1, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@RequestBody Employee employee,
                                                   @PathVariable Integer id){

        Employee updateEmployee = empService.updateEmployee(employee, id);
        return new ResponseEntity<Employee>(updateEmployee, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployee(@PathVariable Integer id) {
        try {
            Employee getSingle = empService.getEmployee(id);
            return new ResponseEntity<>(getSingle, HttpStatus.OK);
        } catch (Exception ex) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping
    public ResponseEntity<List<Employee>> getAllEmployee() {

        try {
            List<Employee> allEmployee = empService.getAllEmployee();
            return new ResponseEntity<List<Employee>>(allEmployee, HttpStatus.OK);

        } catch (Exception exe) {
            return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployee(@PathVariable Integer id) {
        empService.deleteEmployee(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
