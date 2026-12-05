CS 9:EVEN OR ODD USING BITWISE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
        int n=sc.nextInt();

        if((n&1)==0){
             System.out.println( " Even ");
        }
        else{
             System.out.println( " Odd ");
        }
        
    }
}

OUTPUT:

Enter the numbers:
49
 Odd 
