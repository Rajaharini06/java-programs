
class Shape {
}

class Circle extends Shape {
}

class Square extends Shape {
}

class Renderer {

    void draw(Shape s) {
        System.out.println("Drawing Shape");
    }

    void draw(Circle c) {
        System.out.println("Drawing Circle");
    }

    void draw(Square s) {
        System.out.println("Drawing Square");
    }
}

public class Main {
    public static void main(String[] args) {

        Renderer r = new Renderer();

        Shape s1 = new Circle();
        Shape s2 = new Square();

        r.draw(s1);
        r.draw(s2);
    }
}
