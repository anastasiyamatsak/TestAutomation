public class Mailn {
    public static void main(String[] args) {

        Shape[] shapes = {
                new Rectangle(10, 5),
                new Square(6)
        };

        for (Shape shape : shapes) {
            System.out.println(shape);
            System.out.println("Area: " + shape.area());
            System.out.println("Perimeter: " + shape.perimeter());
        }

    }
}