FP 13:SURFACE AREA OF CUBIC

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter length: ");
        double l = sc.nextDouble();

        System.out.print("Enter breadth: ");
        double b = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        double area = 2 * (l * b + b * h + h * l);
        double volume = l * b * h;

        System.out.println("Surface Area = " + area);
        System.out.println("Volume = " + volume);
    }
}

OUTPUT:

Enter length: 38
Enter breadth: 17
Enter height: 29
Surface Area = 4482.0
Volume = 18734.0