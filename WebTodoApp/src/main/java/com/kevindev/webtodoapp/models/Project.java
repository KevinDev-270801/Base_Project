package com.kevindev.webtodoapp.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Project extends  BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private  String name;
    private  String description;

    @OneToMany(mappedBy = "project" , cascade =  CascadeType.ALL)
    private List<Task> tasks = new ArrayList<>();
}
