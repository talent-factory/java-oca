package ch03;

import lombok.Data;

@Data
public class Circle extends Figure {

    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println(this);
    }
}
