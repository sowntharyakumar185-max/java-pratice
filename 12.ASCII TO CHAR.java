12.
import java.util.Scanner;

public class main {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter ASCII value: ");
        int num = sc.nextInt();

        System.out.printf("Character is: %c", (char)num);

    }
}
OUTPUT:
Enter ASCII value: 65
Character is: A