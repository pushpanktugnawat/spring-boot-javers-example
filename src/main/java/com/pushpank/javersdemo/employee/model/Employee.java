package com.pushpank.javersdemo.employee.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.util.UUID;
import lombok.Data;
import org.hibernate.annotations.ColumnTransformer;
import org.javers.core.metamodel.annotation.DiffIgnore;

@Entity
@Table(name = "my_employee")
@Data
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @DiffIgnore
    private Long id;

    @Column
    @ColumnTransformer(
        read = "cast(aes_decrypt(name, 'my secret') as char(255))",
        write = "aes_encrypt(?, 'mysecret')"
    )
    private String name;

    @Column
    @DiffIgnore
    private Long salary;


    @OneToOne(targetEntity = Address.class, fetch = FetchType.LAZY)
    private Address address;



}
