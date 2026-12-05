GB 3:QUADRANT

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter x value:");
        int x = sc.nextInt();

        System.out.println("Enter y value:");
        int y = sc.nextInt();

        if (x > 0 && y > 0) {
            System.out.println("First Quadrant");
        }
        else if (x < 0 && y > 0) {
            System.out.println("Second Quadrant");
        }
        else if (x < 0 && y < 0) {
            System.out.println("Third Quadrant");
        }
        else if (x > 0 && y < 0) {
            System.out.println("Fourth Quadrant");
        }
        else if (x == 0 && y == 0) {
            System.out.println("Origin");
        }
        else if (x == 0) {
            System.out.println("On Y Axis");
        }
        else {
            System.out.println("On X Axis");
        }
    }
}

OUTPUT:Enter x value:
8
Enter y value:
9
First Quadrant