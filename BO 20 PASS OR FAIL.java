BO 20: PASS OR FAIL

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter numbers: ");
       int marks=sc.nextInt();
        if(marks>35 && marks<100){
            System.out.println("pass");   
        }
    else if(marks<35){
           System.out.println("fail");
    }   
        else{
               System.out.println("invalid");
        }
    }
}

OUTPUT:

Enter numbers: 
90
pass
