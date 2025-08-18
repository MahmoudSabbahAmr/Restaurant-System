package com.spring.restaurentt.Model.entity;

import jakarta.persistence.*;
import lombok.*;
import jakarta.persistence.Id;


@Entity
@Table(name = "chef")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Chef {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "chef_id")
    private Integer ChefId;

    @Column(name = "NAME", nullable = false)
    private String ChefName;

    @Column(name = "SPECIALTY")
    private String ChefSpec;

    @Column(name = "LOGO_PATH")
    private String ChefLogoPath;

    @Column(name = "FACEBOOK_LINK")
    private String ChefFacebookLink;

    @Column(name = "TWITTER_LINK")
    private String ChefTwitterLink;

    @Column(name = "INSTAGRAM_LINK")
    private String ChefInstagramLink;
}