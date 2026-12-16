package inheritance;


class Shape {
    double area() {
        return 0;
    }
}

class Circle extends Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {
    double length, width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    double area() {
        return length * width;
    }
}

public class Main7 {
    public static void main(String[] args) {
        Shape s;

        Circle c = new Circle(5);
        Rectangle r = new Rectangle(10, 5);

        s = c;
        System.out.println("Circle Area: " + s.area());

        s = r;
        System.out.println("Rectangle Area: " + s.area());
    }
}
