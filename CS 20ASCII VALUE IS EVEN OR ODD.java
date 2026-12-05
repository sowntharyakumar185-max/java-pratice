CS 20:ASCII VALUE IS EVEN OR ODD

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a character:");
        char ch = sc.next().charAt(0);

        int ascii = (int) ch;

        System.out.println("ASCII value: " + ascii);

        if (ascii % 2 == 0) {
            System.out.println("ASCII value is Even");
        } else {
            System.out.println("ASCII value is Odd");
        }
    }
}

OUTPUT:

Enter a character:
s
ASCII value: 115
ASCII value is Odd
