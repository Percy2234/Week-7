public class TestShapes {
    public static void main(String[] args) {
        Rectangle r = new Rectangle("Rectangle", 4, 5);
        Square s = new Square("Square", 4);
        Hexagon h = new Hexagon("Hexagon", 3);

        System.out.println(r);
        System.out.println("Area: " + r.getArea());
        System.out.println("Perimeter: " + r.getPerimeter());
        System.out.println();
        System.out.println(s);
        System.out.println("Area: " + s.getArea());
        System.out.println("Perimeter: " + s.getPerimeter());
        System.out.println();
        System.out.println(h);
        System.out.println("Area: " + h.getArea());
        System.out.println("Perimeter: " + h.getPerimeter());
    }
}

class Shape {
    String name;

    Shape(String name) {
        this.name = name;
    }

    double getPerimeter() {
        // we have no information about the shape, so let's just return zero here.
        return 0;
    }

    double getArea() {
        // Similarly, we return zero here.
        return 0;
    }
}

class Rectangle extends Shape {
    double width;
    double height;

    Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    double getPerimeter() {
        return 2 * (this.width + this.height);
    }

    @Override
    double getArea() {
        return this.width * this.height;
    }

    @Override
    public String toString() {
        return this.name;
    }
}

class Square extends Rectangle {

    Square(String name, double side) {
        super(name, side, side);
    }

    @Override
    public String toString() {
        return this.name;
    }
}

class Hexagon extends Shape {
    double side;

    Hexagon(String name, double side) {
        super(name);
        this.side = side;
    }

    @Override
    double getPerimeter() {
        return 6 * this.side;
    }

    @Override
    double getArea() {
        return (3 * Math.sqrt(3) / 2) * this.side * this.side;
    }

    @Override
    public String toString() {
        return this.name;
    }
}