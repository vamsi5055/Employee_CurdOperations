package com.EmployeOperations.Service;

import com.EmployeOperations.Entity.Empolyee;

import java.util.List;

public interface EmployeeService {

    Empolyee employe(Empolyee empolyee);
    Empolyee getEmp(int id);
    List<Empolyee> getAllEmp();
    Empolyee updateEmp(int id, Empolyee emp);
    void deleteEmp(int id);
}
