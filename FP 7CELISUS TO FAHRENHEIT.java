FP 7:CELISUS TO FAHRENHEIT

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the celisus: ");
        double c=sc.nextDouble();

      double f=(c*9/5)+32;
        
        System.out.println("Fahrenheit: " + f);
    }
}

OUTPUT:

Enter the celisus: 
49
Fahrenheit: 120.2