CS 18:SINGLE,TWO,THREE DIGIT

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("Enter the numbers:");
   
        int n= sc.nextInt();
        
        if(n<=0 || n<=9  ){
             System.out.println( " single digits ");
        }
            else if(n<=10 || n<=99)
         {
             System.out.println( "two digits");
        }
        else if(n<=100 || n<=999){
            System.out.println( "three digits ");
        }
        else{
            System.out.println( "more than three digits");
        }
        
    }
}

OUTPUT:

Enter the numbers:
135
three digits 