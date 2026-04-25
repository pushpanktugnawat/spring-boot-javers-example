package com.pushpank.javersdemo.employee.outbound;

import com.pushpank.javersdemo.employee.model.Address;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
@JaversSpringDataAuditable
public interface AddressRepository extends JpaRepository<Address, Long> {

}
