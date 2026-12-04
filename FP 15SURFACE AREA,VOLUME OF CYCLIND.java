FP 15:SURFACE AREA,VOLUME OF CYCLINDER

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
           System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        double area = 2 * Math.PI * r * (r + h);
        double volume = Math.PI * r * r * h;

        System.out.println("Surface Area = " + area);
        System.out.println("Volume = " + volume);
    }
}

OUTPUT:

Enter radius: 19
Enter height: 28
Surface Area = 5610.88447931137
Volume = 31755.218542485625