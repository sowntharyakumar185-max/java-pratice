CS 16:2,5 NOT 8 

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
   
        int n = sc.nextInt();
        

        
        if(n%2==0 || n%5==0 || n%8 !=0 ){
             System.out.println( "condition statisfed");
        }
        else {
             System.out.println( "condition is not statisfed ");
        }
    }
}

OUTPUT:

Enter the numbers:
35
condition statisfed
