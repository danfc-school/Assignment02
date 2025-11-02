package org.example;

public class Ellipse {
    //Data Members
    private double majorAxis;
    private double minorAxis;
    private String color;

    //Enum
    public enum string {
        Black, White, Red, Blue
    }

    //Constructor 1x1 Circle
    public Ellipse() {
        this.majorAxis = 1;
        this.minorAxis = 1;
        this.color = "Black";
    }

    //Constructor w 2 Arguments
    public Ellipse(double majorAxis, double minorAxis) {
        this.majorAxis = majorAxis;
        this.minorAxis = minorAxis;
        this.color = "Black";
    }

    //Constructor w All
    public Ellipse(double majorAxis, double minorAxis, String color) {
        this.majorAxis = majorAxis;
        this.minorAxis = minorAxis;
        this.color = color;
    }

    //Calculate the Area
    public double calcArea() {
        return Math.PI * majorAxis * minorAxis;
    }

    //Calculate the Perimeter
    public double calcPerimeter(){
        return 2 * Math.PI * majorAxis * minorAxis;
    }

    //Calculate the Circle
    public boolean isCircle() {
        return majorAxis == minorAxis;
    }

    //To String
    @Override
    public String toString() {
        return String.format(
                "Ellipse [majorAxis = %.2f, minorAxis = %.2f, color = %s, area = %.2f, perimeter = %.2f]",
                majorAxis, minorAxis, color, calcArea(), calcPerimeter()
        );
    }

    //Equals
    @Override
    public boolean equals (Object object) {
        if (this == object) return true;
        if (!(object instanceof Ellipse)) {
            Ellipse other = (Ellipse) object;
            return Double.compare(majorAxis, other.majorAxis) == 0 &&
                    Double.compare(minorAxis, other.minorAxis) == 0 &&
                    color.equals(other.color);
        }
        return false;
    }

    //Getters
    public double getMajorAxis() {
        return majorAxis;
    }
    public double getMinorAxis() {
        return minorAxis;
    }
    public String getColor() {
        return color;
    }

    //Setters
    public void setMajorAxis(double majorAxis) {
        this.majorAxis = majorAxis;
    }
    public void setMinorAxis(double minorAxis) {
        this.minorAxis = minorAxis;
    }
    public void setColor(String color) {
        this.color = color;
    }

}
