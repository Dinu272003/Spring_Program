package org.example.refcode;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Address {
    private String villageName;
    private String subDistName;
    private String distName;

    @Override
    public String toString() {
        return "Address{" +
                "villageName='" + villageName + '\'' +
                "subDistName='" + subDistName + '\'' +
                "distName='" + distName + '\'' +
                '}';
    }
}
