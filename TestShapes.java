// Interface Drawable
interface Drawable {
    void draw();
}

// Abstract class Shape
abstract class Shape {
    protected String name;

    public Shape(String name) {
        this.name = name;
    }

    public abstract double getArea();
    public abstract double getPerimeter();
    public void displayInfo() {
        System.out.println("Tên hình: " + name);
        System.out.println("Diện tích: " + getArea());
        System.out.println("Chu vi: " + getPerimeter());
    }
}

// Rectangle class
class Rectangle extends Shape implements Drawable {
    private double width;
    private double height;

    public Rectangle(String name, double width, double height) {
        super(name);
        this.width = width;
        this.height = height;
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void draw() {
        System.out.println("Vẽ hình chữ nhật: " + name);
    }
}

// Circle class
class Circle extends Shape implements Drawable {
    private double radius;

    public Circle(String name, double radius) {
        super(name);
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void draw() {
        System.out.println("Vẽ hình tròn: " + name);
    }
}

// Main class
public class TestShapes {
    public static void main(String[] args) {
        Shape[] shapes = new Shape[2];
        shapes[0] = new Rectangle("Hình chữ nhật A", 3, 4);
        shapes[1] = new Circle("Hình tròn B", 2);

        for (Shape s : shapes) {
            s.displayInfo();
            if (s instanceof Drawable) {
                ((Drawable) s).draw();
            }
            System.out.println("------------------");
        }
    }
}