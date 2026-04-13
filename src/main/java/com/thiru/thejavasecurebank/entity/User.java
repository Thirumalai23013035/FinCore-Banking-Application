package com.thiru.thejavasecurebank.entity;



import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.math.BigDecimal;
import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String testField;

    private String lastName;

    private String otherName;

    private String gender;

    private String address;

    private String stateofOrigin;

    private String AccountNumber;

    private BigDecimal AccountBalance;

    private String email;

    private String phoneNumber;

    private String Alternative_phoneNumber;

    private String status;

    @CreationTimestamp
    private LocalDate createdAt;

    @UpdateTimestamp
    private LocalDate modifiedAt;




}

