package com.legalassist.model.entity;

import com.legalassist.model.enums.MaritalStatusType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table
public class Client {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String name;

    private String cpf;

    private String nationality;

    @Enumerated(value = EnumType.STRING)
    @Column(name = "marital_status")
    private MaritalStatusType maritalStatus;

    private String work;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;

    @ManyToOne
    @JoinColumn(name = "attorney_id", nullable = false)
    private Attorney attorney;
}
