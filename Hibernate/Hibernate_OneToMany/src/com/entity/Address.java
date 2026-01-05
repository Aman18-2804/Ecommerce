package com.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.persistence.*;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int addId;
    private String city;
    private String state;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Student_id")
    private  Student student;

}
