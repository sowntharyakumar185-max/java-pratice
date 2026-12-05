CS 12:LAST DIGIT ODD OR EVEN

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
   
        int n = sc.nextInt();
        int last=n%10;
        
        if(last%2==0)
             System.out.println( " Even ");
        
        else
             System.out.println( " Odd ");
             
    }
}

OUTPUT:

Enter the numbers:
249
 Odd 