package com.example.luyentap_15.service;

import com.example.luyentap_15.dto.EmployeeDTO;
import com.example.luyentap_15.model.Employee;
import com.example.luyentap_15.model.Department;
import com.example.luyentap_15.repository.EmployeeRepository;
import com.example.luyentap_15.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    @Value("${upload.dir:uploads}")
    private String uploadDir;

    public List<EmployeeDTO> getAllEmployees() {
        return employeeRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public EmployeeDTO getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .map(this::convertToDTO)
                .orElse(null);
    }

    public EmployeeDTO saveEmployee(EmployeeDTO employeeDTO) throws IOException {
        Department department = departmentRepository.findById(employeeDTO.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        Employee employee = new Employee();
        employee.setId(employeeDTO.getId());
        employee.setName(employeeDTO.getName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setStatus(employeeDTO.getStatus());
        employee.setDepartment(department);

        if (employeeDTO.getHireDate() == null) {
            employee.setHireDate(LocalDate.now());
        } else {
            employee.setHireDate(employeeDTO.getHireDate());
        }

        if (employeeDTO.getAvatar() != null && !employeeDTO.getAvatar().isEmpty()) {
            String fileName = saveFile(employeeDTO.getAvatar());
            employee.setAvatar(fileName);
        }

        employee = employeeRepository.save(employee);
        return convertToDTO(employee);
    }

    public void deleteEmployee(Long id) {
        employeeRepository.deleteById(id);
    }

    private String saveFile(MultipartFile file) throws IOException {
        File dir = new File(uploadDir);
        if (!dir.exists()) {
            dir.mkdirs();
        }

        String originalFilename = file.getOriginalFilename();
        String extension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String fileName = System.currentTimeMillis() + "_" + UUID.randomUUID().toString() + extension;

        Path filePath = Paths.get(uploadDir, fileName);
        Files.copy(file.getInputStream(), filePath);

        return fileName;
    }

    private EmployeeDTO convertToDTO(Employee employee) {
        EmployeeDTO dto = new EmployeeDTO();
        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setStatus(employee.getStatus());
        dto.setDepartmentId(employee.getDepartment().getId());
        dto.setAvatarFileName(employee.getAvatar());
        dto.setHireDate(employee.getHireDate());
        return dto;
    }
}

