FP 3:AREA OF TRIANGLE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the area of triangle: ");
        double b=sc.nextDouble();
        double h=sc.nextDouble();
        double area= 0.5*b*h;
        
        System.out.println("Area of the triangle: "+area);
    }
}

OUTPUT:

Enter the area of triangle: 
20 40
Area of the triangle: 400.0
