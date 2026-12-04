FP 11:PERIMETER OF CIRCUMFERENCE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the perimeter of circumference: ");
        double r=sc.nextDouble();
        
        double circumference=2*Math.PI*r;
        
        System.out.println("perimeter of circumference: " + circumference);
    }
}

OUTPUT:

Enter the perimeter of circumference: 
23
perimeter of circumference: 144.51326206513048