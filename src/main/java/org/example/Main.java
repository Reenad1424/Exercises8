package org.example;

public class Main {
    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("       Shapes System         ");
        System.out.println("==========================================");

        // 1.Shape Class
        System.out.println("\n[1] SHAPE CLASS:");
        Shape s1 = new Shape("Purple", false);
        System.out.println("Details  : " + s1.toString());
        System.out.println("Color    : " + s1.getColor());
        System.out.println("Is Filled: " + s1.isFilled());

        // 2.Circle Class
        System.out.println("\n[2] CIRCLE CLASS:");
        Circle c1 = new Circle(7.0, "Blue", true);
        System.out.println("Details  : " + c1.toString());
        System.out.println("Radius   : " + c1.getRadius());
        System.out.printf("Area     : %.2f\n", c1.getArea());
        System.out.printf("Perimeter: %.2f\n", c1.getPerimeter());

        // 3.Rectangle Class
        System.out.println("\n[3] RECTANGLE CLASS:");
        Rectangle r1 = new Rectangle(4.0, 6.0, "Orange", true);
        System.out.println("Details  : " + r1.toString());
        System.out.println("Width    : " + r1.getWidth());
        System.out.println("Length   : " + r1.getLength());
        System.out.println("Area     : " + r1.getArea());
        System.out.println("Perimeter: " + r1.getPerimeter());

        // 4.Square Class
        System.out.println("\n[4] SQUARE CLASS:");
        Square sq1 = new Square(5.0, "Red", true);
        System.out.println("Details  : " + sq1.toString());
        System.out.println("Side     : " + sq1.getSide());
        System.out.println("Area     : " + sq1.getArea());
        System.out.println("Perimeter: " + sq1.getPerimeter());

        // Square modification (the side logic)
        System.out.println("\n[5] SQUARE MODIFICATION:");
        sq1.setSide(10.0);
        System.out.println("Updated Side : " + sq1.getSide());
        System.out.println("Updated Area : " + sq1.getArea()); // Should be 100.0
        System.out.println("Updated Details: " + sq1.toString());


    }
}












