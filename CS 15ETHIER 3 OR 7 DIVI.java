CS 15:ETHIER 3 OR 7 DIVI 

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
   
        int n = sc.nextInt();
      
        if(n%3==0 || n% 7==0 ){
             System.out.println( " Divisible by either 3 or 7 ");
        }
        else {
             System.out.println( "Not Divisible by either 3 or 7 ");
        }
    }
}

OUTPUT:

Enter the numbers:
49
 Divisible by either 3 or 7 