CB 3:ALAPHABET OR NOT

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter :");
         char ch=sc.next().charAt(0);
        
        if(ch>='a' && ch<='z' || ch>='A' && ch<='Z'){
            System.out.println("Alaphabet");
        }
        else {
            System.out.println("Not Alaphabet");
        }

        
    }
}

OUTPUT:

Enter :
[
Not Alaphabet