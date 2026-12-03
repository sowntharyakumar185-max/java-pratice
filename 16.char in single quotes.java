16.char in single quotes

import java.util.Scanner;
class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the character:");

    char ch=sc.next().charAt(0);
        

         System.out.println("'"+ch+ "'");
        
    }
}

OUTPUT:
Enter the character:
B
'B'
