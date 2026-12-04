BO 10:SUM OF FIRST AND LAST OF THREE DIGIT

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter numbers: ");
        int n =sc.nextInt();

        int first=n/100;
        int second=n%10;
      int  sum=first+second;
        System.out.println(sum);

    }
}

OUTPUT:
Enter numbers: 
234
6
