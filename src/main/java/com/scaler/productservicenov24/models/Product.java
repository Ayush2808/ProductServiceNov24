package com.scaler.productservicenov24.models;


import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;

@Getter
@Setter
@Entity(name = "products")
public class Product extends BaseModel implements Serializable {
    private String title;
    private Double price;
    @ManyToOne
    private Category category;
    private String description;
    private String image;
}
