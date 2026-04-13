package org.example;
public class Square extends Rectangle {

    public Square() {
        super();
    }

    public Square(double side) {
        super(side, side); // The length and width are equals
    }

    public Square(double side, String color, boolean filled) {
        super(side, side, color, filled);
    }

    public double getSide() {
        return getWidth(); // or getLength()
    }

    public void setSide(double side) {
        super.setWidth(side);
        super.setLength(side);
    }

    // No need to override getArea and getPerimeter as they work correctly from Rectangle.
    @Override
    public void setWidth(double side) {
        setSide(side);
    }

    @Override
    public void setLength(double side) {
        setSide(side);
    }

    @Override
    public String toString() {
        return "A Square with side=" + getSide() + ", which is " + super.toString();
    }}