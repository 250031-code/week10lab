public class Triangle extends Shape{
    double a, b, c;

    public Triangle(String color, double a, double b, double c) {
        super(color, "Triangle");
        this.a = a;
        this.b = b;
        this.c = c;
    }
    public double getPerimeter() {
        return (a + b + c);
    }
    public double getArea() {
        double s = (a + b + c)/2;
        return Math.sqrt(s*(s - a)*(s - b)*(s - c));
    }
}
