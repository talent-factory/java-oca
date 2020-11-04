package ch03._exercies_;

import lombok.Data;

/**
 * Diese Klasse repräsentiert eine Koorinate [x,y,z] im Raum;
 */
@Data
public class Coordinate {

    private int x, y, z;

    public Coordinate(int x, int y, int z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }
}
