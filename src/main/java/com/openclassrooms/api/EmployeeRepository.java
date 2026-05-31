package com.openclassrooms.api;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.openclassrooms.api.model.Employee;


@Repository
public interface EmployeeRepository extends CrudRepository<Employee, Long> {

}
