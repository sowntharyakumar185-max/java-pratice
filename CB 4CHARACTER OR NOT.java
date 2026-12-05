CB 4:CHARACTER OR NOT

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter :");
         char ch=sc.next().charAt(0);
        
        if(ch>='0' && ch<='9' ){
            System.out.println("Digit");
        }
        else {
            System.out.println("Not Digit");
        }

        
    }
}

OUTPUT:

Enter :
3
Digit
