package org.example;

public class MainStaff {
    static void main() {
        //Address
        Staff.Address addr = new Staff.Address("12A", "100", "Cote Vertu ",
                "Montreal", "QC", "H67G41Y");

        //Staff 1st Constructor
        Staff s1 = new Staff ("Ronaldo");

        //Staff 2nd Constructor
        Staff s2 = new Staff ("Messi", 5, 7, addr);

        //Levels
        s1.increaseEducationLevel();
        s1.increaseExperienceLevel();

        //Prints
        System.out.println(s1);
        System.out.println(s2);

        //Compare
        Staff s3 = new Staff ("Messi", 5, 7, addr);
        System.out.println("\nComparing s2 and s3");
        System.out.println("Using == : " + (s2 == s3));
        System.out.println("Using equals: " + s2.equals(s3));
    }
}
