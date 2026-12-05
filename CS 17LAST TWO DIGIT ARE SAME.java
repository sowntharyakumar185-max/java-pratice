CS 17:LAST TWO DIGIT ARE SAME

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
   
        int a= sc.nextInt();
          int b= sc.nextInt();
        
        if(Math.abs(a%10) == Math.abs(b%10)  ){
             System.out.println( " last digits are same");
        }
        else {
             System.out.println( "last digits are not same ");
        }
    }
}

OUTPUT:

Enter the numbers:
145
145
 last digits are same
