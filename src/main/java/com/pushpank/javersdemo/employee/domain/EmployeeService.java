package com.pushpank.javersdemo.employee.domain;

import com.pushpank.javersdemo.employee.model.Address;
import com.pushpank.javersdemo.employee.model.Employee;
import com.pushpank.javersdemo.employee.outbound.AddressRepository;
import com.pushpank.javersdemo.employee.outbound.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    private final AddressRepository addressRepository;

    @Transactional
    public String create() {
        var employee = employeeRepository.findById(3L).orElse(new Employee());
        employee.setName("Should Ignore Salary update");
        employee.setSalary(1001L);
        var address = new Address();
        address.setAddressLine("Akshat nagar MAnasa");
        address.setPostalCode(459110L);
        address.setStreet("Streeet 1");
        addressRepository.save(address);
        employee.setAddress(address);
        employeeRepository.save(employee);
        return """
            {"message": "Success"}
            """;
    }
}
