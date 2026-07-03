package com.example.demo.employee;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.domain.EmployeeDomain;
import com.example.demo.health.LogExecutionTime;





@RestController
@RequestMapping(value = "/hr/employeedetails")
public class EmployeeController {

    @Autowired
    EmployeeService employeeService;

    private static final Logger LOGGER = LoggerFactory.getLogger(EmployeeController.class);

    @GetMapping("/")
    public String home() {
        return "Employee API is running!";
    }

   

    @PutMapping("/update-access-code")
    @LogExecutionTime
    @ResponseStatus(value = HttpStatus.OK)
    public void update(@RequestParam int id, @RequestParam String accessCode) throws Exception {
	employeeService.updateUserDeviceAccessCode(id, accessCode);
    }

    // Delete
    @DeleteMapping(value = "/delete")
    @LogExecutionTime
    @ResponseStatus(value = HttpStatus.OK)
    public void deleteById(@RequestParam int id) {
	employeeService.deleteById(id);
    }

    @GetMapping("/get")
    @LogExecutionTime
    @ResponseStatus(value = HttpStatus.OK)
    public EmployeeDomain getById(@RequestParam int id) throws Exception {
	EmployeeDomain employeeOut = employeeService.getById(id);
	return employeeOut;
    }

}
