FP 6:Fahrenheit TO CELISUS 

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the Fahrenheit: ");
        double f=sc.nextDouble();

      double c=(f-32)*5/9;
        
        System.out.println("celisus: " + c);
    }
}

OUTPUT:
Enter the Fahrenheit: 
78
celisus: 25.555555555555557