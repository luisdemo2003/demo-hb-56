package com.mycompany.service.service;
import com.mycompany.service.entity.Employee;
import com.mycompany.service.model.Emp;

import java.util.List;

public interface LuisService {
    void oneMany();
    List<Employee> criteriaSearch(int id);
    void createEmployee( Emp emp);
    List<Employee> criteriaAll();
}