package com.app.Ecomm.App.entity;

import com.app.Ecomm.App.UserRole;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name="users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;

    @Enumerated(EnumType.STRING)
    private UserRole role=UserRole.CUSTOMER;

    //here we are using one to one relationship between a user and address such that one user has one address , joining on the basis of address_id which is primary key  and  foreign key in secondtable
    //cascade type.ALL means we are populating all the further actions to this  , orphanremoval is if we delete anything in address table it will automatically be deleted from user

    @OneToOne(cascade = CascadeType.ALL,orphanRemoval = true)
    @JoinColumn(name = "address_id" , referencedColumnName = "id")

    private Address address;
    @CreationTimestamp
    private LocalDateTime createdAt;
    @UpdateTimestamp
    private LocalDateTime updatedAt;

}
