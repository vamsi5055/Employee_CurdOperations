package com.EmployeOperations.Repository;

import com.EmployeOperations.Entity.Empolyee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmpolyeeRepo extends JpaRepository<Empolyee,Integer> {



}
