CS 1:FIND GREATER NUMBER

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter two numbers:");
        int a=sc.nextInt();
        int b=sc.nextInt();

        if(a>b){
             System.out.println( a + "  is greater");
        }
        else if(b>a){
             System.out.println( b + " is greater");
        }
        else{
             System.out.println("Both are equal");
        }
    }
}

OUTPUT:
Enter two numbers:
28 14
28  is greater