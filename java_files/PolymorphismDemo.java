class Shape {
    void draw() {
        System.out.println("Drawing shape");
    }

    void area(int side) {
        System.out.println("Square area: " + side * side);
    }
}

class Circle extends Shape {
    @Override
    void draw() {
        System.out.println("Drawing circle");
    }
}

public class PolymorphismDemo {
    public static void main(String[] args) {

        Shape s = new Circle();   // Runtime polymorphism
        s.draw();

        Shape sh = new Shape();
        sh.area(5);              // Compile-time polymorphism
    }
}
