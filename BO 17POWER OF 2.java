BO 17:POWER OF 2

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter numbers: ");
        int n =sc.nextInt();
     
        System.out.println(n > 0 && (n & (n - 1)) == 0);

    }
}

OUTPUT:

Enter numbers: 
20
false
