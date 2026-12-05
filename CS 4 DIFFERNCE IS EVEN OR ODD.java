CS 4: DIFFERNCE IS EVEN OR ODD 

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
        int a=sc.nextInt();
         int b=sc.nextInt();
         int diff = Math.abs(a-b);
        if(diff%2==0)
             System.out.println("Even" );
        else 
             System.out.println(" Odd");
    }
}

OUTPUT:

Enter the numbers:
12 6
Even
