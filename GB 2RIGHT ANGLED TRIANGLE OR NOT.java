GB 2:RIGHT ANGLED TRIANGLE OR NOT

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter three sides:");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();

        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("Invalid Triangle");
        }
        else {
            int max = Math.max(a, Math.max(b, c));

            if (a + b > c && a + c > b && b + c > a) {

                if (max == a && b * b + c * c == a * a ||
                    max == b && a * a + c * c == b * b ||
                    max == c && a * a + b * b == c * c) {
                    System.out.println("Right Angled Triangle");
                }
                else {
                    System.out.println("Not a Right Angled Triangle");
                }
            }
            else {
                System.out.println("Invalid Triangle");
            }
        }

        sc.close();
    }
}

OUTPUT:
Enter three sides:
8
4
8
Not a Right Angled Triangle