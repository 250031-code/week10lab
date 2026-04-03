public class ShapeDemo {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle("red", 1),
                new Rectangle("green", 10, 20),
                new Triangle("brown", 25, 24, 30),
                new Rectangle("yellow", 2, 3),
                new Triangle("grey", 3876, 3987, 533),
                new Circle("blue", 2)
        };
        double total = 0;
        Shape largest = shapes[0];
        for (Shape s : shapes) {
            s.displayInfo();
            total += s.getArea();
            if (s.getArea()>largest.getArea()) largest = s;
        }
        System.out.println(largest.getArea());
        System.out.println(total);
    }
}
