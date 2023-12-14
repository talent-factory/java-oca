package _99exam.assignment;

@SuppressWarnings("all")
public class ArrayTest {

    public static void main(String[] args) {

        Shirt s = new Shirt();

        Shirt[] shirt = {s, new Shirt(1), getMyShirt()};
    }

    static Shirt getMyShirt() {
        return new Shirt(7);
    }
}

class Shirt {
    int i;

    Shirt() {
    }

    Shirt(int i) {
        this.i = i;
    }
}
