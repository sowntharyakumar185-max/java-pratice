FP 14:SURFACE AREA,VOLUME OF SPHERE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
           System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        double area = 4 * Math.PI * r * r;
        double volume = (4.0 / 3) * Math.PI * r * r * r;

        System.out.println("Surface Area = " + area);
        System.out.println("Volume = " + volume);
    }
}

OUTPUT:

Enter radius: 26
Surface Area = 8494.8665353068
Volume = 73622.1766393256
