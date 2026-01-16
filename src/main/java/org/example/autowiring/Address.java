package org.example.autowiring;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    private String village;
    private String subDist;
    private String Dist;

    @Override
    public String toString() {
        return "Address{" +
                "village='" + village + '\'' +
                ", subDist='" + subDist + '\'' +
                ", Dist='" + Dist + '\'' +
                '}';
    }
}
