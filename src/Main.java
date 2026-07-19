public class Main {

    public static void main(String[] args) {

        Shape[] shapes = {
                new Rectangle("Hinh chu nhat", 5, 4),
                new Circle("Hinh tron", 3),
                new Rectangle("Hinh chu nhat", 8, 2),
                new Circle("Hinh tron", 6)
        };

        for (Shape shape : shapes) {
            shape.displayInfo();
            ((Drawable) shape).draw();
            System.out.println("-------------------------");
        }

    }
}