package com.result.view.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "result_viewer_marks")

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Mark {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String subjectName;

    private String marks;

    private String maxMarks;

    private String feedback;

    private String grade;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private Student student;

}

