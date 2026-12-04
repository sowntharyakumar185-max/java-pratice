FP 4:AREA OF CRICLE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the area of cricle: ");
        double r=sc.nextDouble();
      
        double area= Math.PI*r*r;
        
        System.out.println("Area of the cricle: "+area);
    }
}

OUTPUT:

Enter the area of cricle: 
24
Area of the cricle: 1809.5573684677208