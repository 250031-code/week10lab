public class Rectangle extends Shape{
    double width, height;
    public Rectangle(String color, double width, double height) {
        super(color, "Rectangle");
        this.width = width;
        this.height = height;
    }
    public double getArea() {
        return (width * height);
    }
    public double getPerimeter() {
        return (2 * (width + height));
    }
}
