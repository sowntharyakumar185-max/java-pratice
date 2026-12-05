GB 6:SQUARE ,RECTANGLE

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter four sides:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        int d = sc.nextInt();

        if (a <= 0 || b <= 0 || c <= 0 || d <= 0) {
            System.out.println("Invalid Shape");
        }
        else if (a == b && b == c && c == d) {
            System.out.println("Square");
        }
        else if (a == c && b == d) {
            System.out.println("Rectangle");
        }
        else {
            System.out.println("Neither Square nor Rectangle");
        }

        sc.close();
    }
}

OUTPUT:

Enter three sides:
6 6 6
Valid Triangle