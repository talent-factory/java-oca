package ch03._exercies_;

import lombok.Data;

@Data
public class Airplane {

    private final String brand;
    Coordinate coords;

    public Airplane(String brand, Coordinate coords) {
        this.brand = brand;
        this.coords = coords;
    }
}
