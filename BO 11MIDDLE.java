BO 11:MIDDLE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter numbers: ");
        int n =sc.nextInt();

        int middle = ((n/10)%10);
        
        System.out.println(middle);

    }
}

OUTPUT:
Enter numbers: 
234
3
