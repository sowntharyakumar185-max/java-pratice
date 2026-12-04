FP 9:PERIMETER OF RECTANGLE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the length: ");
        double l=sc.nextDouble();

          System.out.println("Enter the breath: ");
        double b=sc.nextDouble();
        
        double rectangle=2*(l+b);
        
        System.out.println("perimeter of rectangle: " + rectangle);
    }
}

OUTPUT:

Enter the length: 
24
Enter the breath: 
34
perimeter of rectangle: 116.0