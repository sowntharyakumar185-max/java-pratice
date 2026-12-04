FP 1:AREA OF RECTANGLE 

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the length & breath: ");
        double l=sc.nextDouble();

        
        double b=sc.nextDouble();

        double area= l*b;
        
        System.out.println("Area of the rectangle: "+area);
    }
}

OUTPUT:
 Enter the length & breath: 
12 45
Area of the rectangle: 540.0