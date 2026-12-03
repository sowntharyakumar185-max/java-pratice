17.two char with double quotes

import java.util.Scanner;
class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        System.out.println("Enter the character:");

   String a=sc.next();
  String b=sc.next();      

         System.out.println("\"" + a + "\" \"" + b + "\"");
        
    }
}
OUTPUT:
Enter the character:
sowntharya
balavikram
"sowntharya" "balavikram"