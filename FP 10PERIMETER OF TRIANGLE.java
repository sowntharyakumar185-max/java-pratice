FP 10:PERIMETER OF TRIANGLE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the perimeter of triangle: ");
        double a=sc.nextDouble();

        double b=sc.nextDouble();

        double c=sc.nextDouble();
         
        
        double triangle=a+b+c;
        
        System.out.println("perimeter of triangle: " + triangle);
    }
}

OUTPUT:

Enter the perimeter of triangle: 
13
24
11
perimeter of triangle: 48.0
