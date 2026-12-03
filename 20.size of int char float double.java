20.size of int char float double

import java.util.Scanner;
class Main {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

           System.out.println("size of char: "+Character.BYTES+"bytes");
           System.out.println("size of char: "+Integer.BYTES+"bytes");
           System.out.println("size of char: "+Float.BYTES+"bytes");
          System.out.println("size of char: "+Double.BYTES+"bytes");
    }
}

OUTPUT:
size of char: 2bytes
size of char: 4bytes
size of char: 4bytes
size of char: 8bytes