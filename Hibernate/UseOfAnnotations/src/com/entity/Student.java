package com.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;

@Entity
@Table(name = "student_data")
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "student_id", nullable = false, updatable = false)
    private int id;
    @Column(name = "student_name", nullable = false, length = 20)
    private String name;

    @Transient
    private  String city;

//    @Temporal(TemporalType.TIMESTAMP)
//    private Date date;

//    @Temporal(TemporalType.TIME)
//    private Date date;

//    @Temporal(TemporalType.DATE)
//    private Date date;

    @Column(name = "Date", nullable = false, updatable = false)
    public LocalDate localDate;

}
