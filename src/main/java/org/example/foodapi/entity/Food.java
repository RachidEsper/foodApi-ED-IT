package org.example.foodapi.entity;

import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
public class Food {

    private long id;

    private String name;

    private Integer calories;

}
