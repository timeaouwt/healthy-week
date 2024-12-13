package com.github.timeaouwt.javaproject.domain;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "recipe")
@Data
public class Recipe {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;

    private String name;

    public String getName(){
        return this.name;
    }
    private String diet;

    public String getDiet(){
        return this.diet;
    }
    private String daytime;
    public String getDaytime(){
        return this.daytime;
    }
    private Integer duration;
    private String description;
    public String getDescription(){
        return this.description;
    }
    //  @ElementCollection
    // private List<String> ingredients;

}
