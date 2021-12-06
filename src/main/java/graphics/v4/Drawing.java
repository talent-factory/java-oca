package graphics.v4;

@SuppressWarnings("DuplicatedCode")
public class Drawing {

    public static void main(String[] args) throws InterruptedException {

        Compositum content = new Compositum();
        Display drawing = new Display(content);
        History history = new History();

        Figure square = new Rectangle(100, 100, 100, 100);
        Figure rectangle = new Rectangle(200, 250, 100, 150);
        Figure circle = new Circle(400, 120, 100);
        Figure line = new Line(200, 500, 400, 350);

        content.add(square);
        content.add(rectangle);
        content.add(circle);
        content.add(line);

        drawing.display();

        int LOOP_COUNT = 100;
        for (int i = 0; i < LOOP_COUNT; i++) {
            content.setLocation(1, 1); // Move 1 Pixel
            history.push(drawing.createState());
            drawing.display();
            Thread.sleep(50);
        }

        for (int i = 0; i < LOOP_COUNT; i++) {
            Thread.sleep(50);
            drawing.undo(history.pop());
            drawing.display();
        }
    }
}
