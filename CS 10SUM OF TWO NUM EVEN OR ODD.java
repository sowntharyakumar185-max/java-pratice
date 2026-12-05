CS 10:SUM OF TWO NUM EVEN OR ODD

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
        int a=sc.nextInt();
         int b=sc.nextInt();
        int sum=a+b;
        
        if(sum%2==0)
             System.out.println( " Even ");
        
        else
             System.out.println( " Odd ");
         
        
    }
}

OUTPUT:

Enter the numbers:
80 30
 Even 
