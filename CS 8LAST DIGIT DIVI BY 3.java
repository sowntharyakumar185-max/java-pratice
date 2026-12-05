CS 8:LAST DIGIT DIVI BY 3

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
        int n=sc.nextInt();

        int last=Math.abs(n%10);

        if(last%3==0){
             System.out.println( "The number is diviblse by 3 ");
        }
        else{
             System.out.println( "The number is not diviblse by 3 ");
        }
        
    }
}

OUTPUT:

Enter the numbers:
159
The number is diviblse by 3 