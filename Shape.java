public abstract class Shape {
    String color;
    String name;
    public Shape(String color, String name) {
        this.color = color;
        this.name = name;
    }
    public abstract double getArea();
    public abstract double getPerimeter();
    public void displayInfo() {
        System.out.println(name + " " + color + " " + getArea() + " " + getPerimeter());
    }
}
