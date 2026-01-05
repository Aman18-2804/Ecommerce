package com.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Studnent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  int studId;
    private String studName;
    private String studSubj;

    @OneToOne(cascade = CascadeType.ALL)
    private Address address;
}
