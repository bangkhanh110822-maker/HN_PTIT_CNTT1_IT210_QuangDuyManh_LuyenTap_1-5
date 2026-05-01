package com.example.luyentap_15.config;

import com.example.luyentap_15.model.Department;
import com.example.luyentap_15.model.Employee;
import com.example.luyentap_15.repository.DepartmentRepository;
import com.example.luyentap_15.repository.EmployeeRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;
    
    public DataInitializer(DepartmentRepository departmentRepository, 
                          EmployeeRepository employeeRepository) {
        this.departmentRepository = departmentRepository;
        this.employeeRepository = employeeRepository;
    }
    
    @Override
    public void run(String... args) throws Exception {
        if (departmentRepository.count() == 0) {
            Department dept1 = Department.builder()
                    .name("Phòng IT")
                    .location("Tầng 1")
                    .build();
            
            Department dept2 = Department.builder()
                    .name("Phòng Nhân Sự")
                    .location("Tầng 2")
                    .build();
            
            Department dept3 = Department.builder()
                    .name("Phòng Kinh Doanh")
                    .location("Tầng 3")
                    .build();
            
            dept1 = departmentRepository.save(dept1);
            dept2 = departmentRepository.save(dept2);
            dept3 = departmentRepository.save(dept3);
            
            Employee emp1 = Employee.builder()
                    .name("Nguyễn Văn A")
                    .email("nguyenvana@example.com")
                    .status("Đang làm việc")
                    .department(dept1)
                    .hireDate(LocalDate.now())
                    .build();
            
            Employee emp2 = Employee.builder()
                    .name("Trần Thị B")
                    .email("tranthib@example.com")
                    .status("Đang làm việc")
                    .department(dept2)
                    .hireDate(LocalDate.now())
                    .build();
            
            Employee emp3 = Employee.builder()
                    .name("Lê Văn C")
                    .email("levanc@example.com")
                    .status("Đang làm việc")
                    .department(dept3)
                    .hireDate(LocalDate.now())
                    .build();
            
            employeeRepository.save(emp1);
            employeeRepository.save(emp2);
            employeeRepository.save(emp3);
            
            System.out.println("Data initialized successfully!");
        }
    }
}

