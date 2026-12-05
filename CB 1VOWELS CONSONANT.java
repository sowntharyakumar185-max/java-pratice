CB 1:VOWELS CONSONANT 

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the character:");
        char ch=sc.next().charAt(0);

        if(ch=='a'|| ch=='e'|| ch=='i'|| ch=='o'|| ch=='u' ||
      ch=='A'|| ch=='E'|| ch=='I'|| ch=='O'|| ch=='U' ){
        System.out.println("Vowels");}
        else if((ch>='a' && ch<='z') || (ch>='A' && ch<='Z'  )){
        System.out.println("consonant"); }
        else{
            System.out.println("Not a alphabet");}
    }
}

OUTPUT:Enter the character:
d
consonant