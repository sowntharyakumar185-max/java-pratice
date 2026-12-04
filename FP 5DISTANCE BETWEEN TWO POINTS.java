FP 5:DISTANCE BETWEEN TWO POINTS

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the x1: ");
        double x1=sc.nextDouble();

          System.out.println("Enter the x2: ");
        double x2=sc.nextDouble();

          System.out.println("Enter the y1: ");
        double y1=sc.nextDouble();

          System.out.println("Enter the y2: ");
        double y2=sc.nextDouble();
        
      double distance=Math.sqrt(Math.pow(x2-x1,2)+Math.pow(y2-y1,2));
        
        System.out.println("distance between two points: " + distance);
    }
}

OUTPUT:

Enter the x1: 
34
Enter the x2: 
56
Enter the y1: 
34
Enter the y2: 
68
distance between two points: 40.496913462633174