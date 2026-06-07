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
@Entity
@Table(name = "books", schema = "devbootcamp")
public class BookEntity {

    @Id
    private Integer id;

    private String name;
    private String author;
}
