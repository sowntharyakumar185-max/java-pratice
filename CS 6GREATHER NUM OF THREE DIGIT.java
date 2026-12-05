CS 6:GREATHER NUM OF THREE DIGIT

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter three numbers:");
        int a=sc.nextInt();
         int b=sc.nextInt();
        int c=sc.nextInt();

        if(a>b && a>c){
            System.out.println( a + " is greater");
        }
        else if(b>c){
            System.out.println( b + " is greater");
        }
        else{
            System.out.println( "c is greater");
        }
        
    }
}

OUTPUT:

Enter three numbers:
20 40 10
40 is greater
