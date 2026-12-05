CS 5:THREE DIGIT OR NOT

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
        int n=sc.nextInt();

        if(n>=100 && n<999 || n>= -100 && n< -999)
            System.out.println("The number is 3 digit" );
        else
             System.out.println("The number is not 3 digit" );
    }
}

OUTPUT:

Enter the numbers:
643
The number is 3 digit
