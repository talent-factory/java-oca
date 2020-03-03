package enums;

import java.awt.*;

public class EnumExample {

    Color c;

    public static void main(String[] args) {

        CoffeeSize size = CoffeeSize.HUGE;

        System.out.println(size.ordinal());
        System.out.println(size.getName());
    }

    public void setSize(CoffeeSize size) {

    }
}
