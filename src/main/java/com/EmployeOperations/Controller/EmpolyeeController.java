package com.EmployeOperations.Controller;

import com.EmployeOperations.Entity.Empolyee;
import com.EmployeOperations.Service.EmployeeServiceImpl;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class EmpolyeeController {

    @Autowired
    EmployeeServiceImpl service;


    @PostMapping("/employees")
    public ResponseEntity<Empolyee> save(@Valid @RequestBody Empolyee emp){
        return new ResponseEntity<>(service.employe(emp), HttpStatus.CREATED);

    }

    @GetMapping("/employees/{id}")
    public ResponseEntity<Empolyee> getemp(@PathVariable int id) {
        return ResponseEntity.ok(service.getEmp(id));
    }
    @GetMapping("/employees")
    public ResponseEntity<List<Empolyee>> getAllEmp() {
        return ResponseEntity.ok(service.getAllEmp());
    }
    @PutMapping("/employees/{id}")
    public ResponseEntity<Empolyee> update(@PathVariable int id,@Valid @RequestBody Empolyee emp){

        return ResponseEntity.ok(service.updateEmp(id,emp));

    }

    @DeleteMapping("/employees/{id}")
    public ResponseEntity<String> deleteEmp(@PathVariable int id){
        service.deleteEmp(id);
        return ResponseEntity.ok("Employee deleted Successfully");
    }

}
