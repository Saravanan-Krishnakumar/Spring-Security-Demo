package com.example.springsecurity.serviceImpl;

import com.example.springsecurity.dao.DepartmentRepository;
import com.example.springsecurity.exception.DepartmentNotFoundException;
import com.example.springsecurity.model.Department;
import com.example.springsecurity.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentServiceImpl implements DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    @Override
    public Department addDepartment(Department department) {
        if(null != department) {
            return departmentRepository.save(department);
        }
        return null;
    }

    @Override
    public String deleteDepartment(Long deptId) {
        Department dept = null;
        if(null != deptId) {
            dept = departmentRepository.findById(deptId).orElseThrow(() -> new DepartmentNotFoundException("Invalid deparment Id"));
            departmentRepository.deleteById(deptId);
        }
        return "Department " + dept.getDeptName() + " deleted Successfully";
    }
}
