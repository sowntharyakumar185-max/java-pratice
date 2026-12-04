BO 19:MAXINUM NUMBER

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter numbers: ");
       int a=sc.nextInt();
         int b=sc.nextInt();
        int c=sc.nextInt();
        System.out.println((a>b && a>c)?a:(b>c)?b:c);
        
    }
}

OUTPUT:
Enter numbers: 
20 30 50
50
