25.address

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter your name:");
        String name = sc.nextLine();

        System.out.println("Enter your street:");
        String street = sc.nextLine();

        System.out.println("Enter your city:");
        String city = sc.nextLine();

        System.out.println("Enter your state:");
        String state = sc.nextLine();

        System.out.println("Name: " + name + "\nStreet: " + street + "\nCity: " + city + "\nState: " + state);
    }
}

OUTPUT:
Enter your name:
sowntharya
Enter your street:
kumarapalayam
Enter your city:
nammakal
Enter your state:
tamilnadu
Name: sowntharya
Street: kumarapalayam
City: nammakal
State: tamilnadu