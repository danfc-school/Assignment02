package org.example;

public class MainEllipse {
    static void main() {
        //3 Ellipses all using different Constructors
        Ellipse ellipse1 = new Ellipse();
        Ellipse ellipse2 = new Ellipse(4, 5);
        Ellipse ellipse3 = new Ellipse(6, 7, "Red");

        //Prints
        System.out.println(ellipse1);
        System.out.println(ellipse2);
        System.out.println(ellipse3);

        //Check if the Ellipses are Circles
        System.out.println("\nCheck if these ellipses are all circles");
        System.out.println("ellipse1 is a circle? " + ellipse1.isCircle());
        System.out.println("ellipse2 is a circle? " + ellipse2.isCircle());
        System.out.println("ellipse3 is a circle? " + ellipse3.isCircle());

        //Compare 2 Ellipses w the same Constructors and Numbers
        Ellipse ellipse4 = new Ellipse(4,2);
        System.out.println("\nComparing ellipse2 and ellipse 4");
        System.out.println("Using == : " + (ellipse2 == ellipse4));
        System.out.println("Using equals : " + ellipse2.equals(ellipse4));

    }


}


