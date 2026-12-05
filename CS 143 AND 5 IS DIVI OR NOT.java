CS 14:3 AND 5 IS DIVI OR NOT

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
   
        int n = sc.nextInt();
      
        if(n%3==0 && n%5==0){
             System.out.println( " The number 3 and 5 is divisible ");
        }
        else {
             System.out.println( "  The number 3 and 5 is not divisible");
        }
    }
}

OUTPUT:

Enter the numbers:
30
 The number 3 and 5 is divisible 