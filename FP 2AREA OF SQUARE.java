FP 2:AREA OF SQUARE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the area: ");
        double s=sc.nextDouble();

        double area= s*s;
        
        System.out.println("Area of the square: "+area);
    }
}

OUTPUT:
Enter the area: 
40
Area of the square: 1600.0
