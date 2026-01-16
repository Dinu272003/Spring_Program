package org.example.componentannotation;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Component()
@Scope("prototype")
public class Laptop {
    @Value("#{10+20}")
    private int laptopId;
    @Value("HP")
    private String name;
    @Value("#{ T(java.lang.Math).sqrt(144) }")
    private double square;

    @Value("10000")
    private double price;

    @Value("#{option}")
    private List<String> options;

    @Value("#{ 1> 3 ? 'Yes':'No'}")
    private boolean check;

    @Override
    public String toString() {
        return "Laptop{" +
                "laptopId=" + laptopId +
                ", name='" + name + '\'' +
                ", square=" + square +
                ", price=" + price +
                ", options=" + options +
                ", check=" + check +
                '}';
    }
}
