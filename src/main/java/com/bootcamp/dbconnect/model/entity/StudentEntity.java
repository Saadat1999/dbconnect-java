package com.bootcamp.dbconnect.model.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "devbootcamp", schema = "devbootcamp")
public class StudentEntity {

    @Id
    private Integer id;

    private String name;
    private String surname;
}
