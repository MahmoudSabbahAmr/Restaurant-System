package com.spring.restaurentt.Model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contactInfo")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class ContactInfo {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "contact_name")
    private String name;
    @Column(name = "contact_email")
    private String email;
    @Column(name = "contact_subject")
    private String subject;
    @Column(name = "contact_message")
    private String message;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;
}
