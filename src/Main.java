public class Main {
    public static void main(String[] args) {
//سshape
        System.out.println("its shape");
        Shape s1 = new Shape();
        Shape s2 = new Shape("red", true);
        System.out.println(s1.toString());
        System.out.println(s2.toString());
//circle
        System.out.println("its circle");
        Circle c1 = new Circle();
        Circle c2 = new Circle(2.5, "blue", true);
        System.out.println(c1.toString());
        System.out.println(c2.toString());
        System.out.println("Area: " + c2.getArea());
        System.out.println("Perimeter: " + c2.getPerimeter());
//rectngla
        System.out.println("its rectngle");
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(3.0, 5.0, "yellow", false);
        System.out.println(r1.toString());
        System.out.println(r2.toString());
        System.out.println("Area: " + r2.getArea());
        System.out.println("Perimeter: " + r2.getPerimeter());
//square
        System.out.println("its square");
        Square sq1 = new Square();
        Square sq2 = new Square(4.0, "pink", false);
        System.out.println(sq1.toString());
        System.out.println(sq2.toString());
        System.out.println("Area: " + sq2.getArea());
        System.out.println("Perimeter: " + sq2.getPerimeter());
    }
}


