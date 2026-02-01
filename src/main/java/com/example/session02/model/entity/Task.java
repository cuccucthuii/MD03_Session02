package com.example.session02.model.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
//@Entity fix cung data nen khoong can annotation @Entity
public class Task {
    //(id, title, description, priority, assignedTo).
    private Integer id;
    private String title;
    private String description;
    private int priority; // muc do uu tien
    private int assignedTo; // giao cho ai
}
