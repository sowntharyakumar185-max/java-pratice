CS 13:POSITIVE NEGATIVE ZERO

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
   
        int n = sc.nextInt();
      
        if(n>0){
             System.out.println( " positive ");
        }
        else if(n<0){
             System.out.println( " negative");
        }
        else{
                 System.out.println( "zero");
        }
    }
}

OUTPUT:

Enter the numbers:
-23
 negative

