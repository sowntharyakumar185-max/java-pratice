CS 11:FIRST DIGIT ODD OR EVEN

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
   
        int n = Math.abs(sc.nextInt());
          int first=n/100;
        
        if(first%2==0)
             System.out.println( " Even ");
        
        else
             System.out.println( " Odd ");
             
    }
}

OUTPUT:

Enter the numbers:
142
 Odd 