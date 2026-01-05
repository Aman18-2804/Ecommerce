package com.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedNativeQuery;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@NamedNativeQuery
        (name = "deleteData",
                query = "Delete FROM  Laptop  Where id = 1",
                resultClass = Laptop.class)
//        (name = "updateData",
//                query = "Update Laptop Set name = 'Dell' Where id = 1",
//                resultClass = Laptop.class)
//        (name = "getAll",
//        query = "Select * FROM Laptop",
//        resultClass = Laptop.class)
//        (name = "InsertData",
//                query = "Insert into Laptop values(1,'HP',50000)",
//                resultClass = Laptop.class)
public class Laptop {
    @Id
    private int id;
    private String name;
    private int price;
}
