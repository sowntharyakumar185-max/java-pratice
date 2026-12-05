CS 7:SMALLER NUM OF THREE DIGIT

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter three numbers:");
        int a=sc.nextInt();
         int b=sc.nextInt();
        int c=sc.nextInt();

        if(a<b && a<c){
            System.out.println( a + " is Smaller");
        }
        else if(b<c){
            System.out.println( b + " is Smaller ");
        }
        else{
            System.out.println( "c is greater");
        }
        
    }
}

OUTPUT:

Enter three numbers:
10 40 20
10 is Smaller