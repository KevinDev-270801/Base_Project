package com.kevindev.webtodoapp.models;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.kevindev.webtodoapp.utils.PriorityEnum;
import com.kevindev.webtodoapp.utils.StatusEnum;
import jakarta.persistence.*;
import lombok.*;

import java.sql.Blob;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Task extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Lob
    private String description;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDateTime deadline;
    @Enumerated(EnumType.STRING)
    private PriorityEnum priority;
    @Enumerated(EnumType.STRING)
    private StatusEnum status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "project_id",  referencedColumnName = "id")
    private Project project;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinTable( name = "task_tag",
    joinColumns = @JoinColumn(name = "task_id", referencedColumnName = "id"),
    inverseJoinColumns = @JoinColumn(name = "tag_id", referencedColumnName = "id"))
    private List<Tag> tags = new ArrayList<>();
}
