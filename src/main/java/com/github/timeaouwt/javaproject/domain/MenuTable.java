package com.github.timeaouwt.javaproject.domain;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.List;


public class MenuTable {

    private Long tableId;
    private Long userId;

    //getters setters
}
