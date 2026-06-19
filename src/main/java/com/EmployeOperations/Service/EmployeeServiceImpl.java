package com.EmployeOperations.Service;

import com.EmployeOperations.Entity.Empolyee;
import com.EmployeOperations.Repository.EmpolyeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class EmployeeServiceImpl implements EmployeeService{

    @Autowired
    EmpolyeeRepo repo;


    @Override
    public Empolyee employe(Empolyee empolyee) {
        return repo.save(empolyee);
    }

    @Override
    public Empolyee getEmp(int id) {
        return repo.findById(id)
                .orElseThrow(()->new RuntimeException("Employee not found"));
    }

    @Override
    public List<Empolyee> getAllEmp() {
        return repo.findAll();
    }

    @Override
    public Empolyee updateEmp(int id, Empolyee emp) {
       Empolyee exiting= getEmp(id);

       exiting.setName(emp.getName());
       exiting.setEmail(emp.getEmail());
       exiting.setDepartment(emp.getDepartment());
       exiting.setSalary(emp.getSalary());

       return repo.save(exiting);

    }

    @Override
    public void deleteEmp(int id) {

        repo.deleteById(id);

    }
}
