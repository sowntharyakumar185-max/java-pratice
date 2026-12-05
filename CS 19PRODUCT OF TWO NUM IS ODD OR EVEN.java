CS 19:PRODUCT OF TWO NUM IS ODD OR EVEN

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
   
        int a = sc.nextInt();
        int b = sc.nextInt();

        int product =a*b;
        
        if(product%2==0 ){
             System.out.println( " Even");
        }
        else {
             System.out.println( "Odd ");
        }
    }
}

OUTPUT:

Enter the numbers:
30 20
 Even
