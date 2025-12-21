package com.example.getalado.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Products {
    private Long id;
    private Long name;
    private Long price;

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public Long getName() {
        return name;
    }

    public void setName(Long name) {
        this.name = name;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice() {
        setPrice((Double) null);
    }

    public void setPrice(Long price) {
        this.price = price;
    }

    public void setPrice(Double price) {
        
    }
}