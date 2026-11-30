package com.example.gift.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class JobPost {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer postId;
    private String postProfile;
    private String postDesc;
    private Integer reqExperience;

    @ElementCollection
    @CollectionTable(
            name = "job_post_tech_stack",
            joinColumns = @JoinColumn(name = "post_id")
    )
    @Column(name = "technology")
    private List<String> postTechStack;
}
