package ch03._exercies_;

import lombok.Data;

@Data
public class WaterTower {

    private final int height;
    private final Coordinate coords;

    public WaterTower(Coordinate coords) {
        this.coords = coords;
        this.height = coords.getZ();
    }
}
