FP 12:AREA,VOLUME,PERIMETER OF CUBE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the side: ");
        double s=sc.nextDouble();

        double area=6*s*s;
        double volume=s*s*s;
        double perimeter=12*s;
       
        
        System.out.println("area of cube: " + area);
          System.out.println("area of volume: " + volume);
          System.out.println("area of perimeter: " + perimeter);
    }
}

OUTPUT:

Enter the side: 
16
area of cube: 1536.0
area of volume: 4096.0
area of perimeter: 192.0