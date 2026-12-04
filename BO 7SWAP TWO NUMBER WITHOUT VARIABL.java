BO 7:SWAP TWO NUMBER WITHOUT VARIABLE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter two values: ");
        int a=sc.nextInt();
       int b=sc.nextInt();
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("a: "+a );
        System.out.println("b: "+ b);
    }
}

OUTPUT:
Enter two values: 
40 50
a: 50
b: 40