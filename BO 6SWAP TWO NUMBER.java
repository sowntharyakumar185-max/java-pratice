BO 6:SWAP TWO NUMBER

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two values: ");
        int a=sc.nextInt();
       int b=sc.nextInt();
        int temp =a;
       a=b;
        b=temp;
        System.out.println("a: "+a );
        System.out.println("b: "+ b);
    }
}

OUTPUT:
Enter two values: 
20 30
a: 30
b: 20