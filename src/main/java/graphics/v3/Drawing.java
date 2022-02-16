package graphics.v3;

@SuppressWarnings("DuplicatedCode")
public class Drawing {

    public static void main(String[] args) throws InterruptedException {

        Compositum content = new Compositum();
        Display drawing = new Display(content);

        Figure square = new Rectangle(100, 100, 100, 100);
        Figure rectangle = new Rectangle(200, 250, 100, 150);
        Figure circle = new Circle(400, 120, 100);
        Figure line = new Line(200, 500, 400, 350);

        content.add(square);
        content.add(rectangle);
        content.add(circle);
        content.add(line);

        Compositum c2 = new Compositum();
        c2.add( new Circle(200, 200, 100));

        content.add(c2);

        drawing.display();
        for (int i = 0; i < 100; i++) {
            content.setLocation(1, 1); // Move 1 Pixel
            drawing.display();
            Thread.sleep(50);
        }
    }
}
