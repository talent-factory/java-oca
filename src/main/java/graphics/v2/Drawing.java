package graphics.v2;

@SuppressWarnings("DuplicatedCode")
public class Drawing {

    public static void main(String[] args) {

        Compositum content = new Compositum();
        Display drawing = new Display(content);

        Figure square = new Rectangle(100, 100, 100, 100);
        Figure rectangle = new Rectangle(200, 250, 100, 150);
        Figure circle = new Circle(400, 120, 100);

        content.add(square);
        content.add(rectangle);
        content.add(circle);

        drawing.display();
    }
}
