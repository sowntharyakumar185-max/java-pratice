BO 15.AVERAGE

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter numbers: ");
        int a =sc.nextInt();
      int b=sc.nextInt();
        int c =sc.nextInt();
        int sum=a+b+c;
        System.out.println("Average:"+(sum)/2);

    }
}

OUTPUT:

Enter numbers: 
20 50 30
Average:50