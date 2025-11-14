package Assignment_1;

import java.util.Scanner;

public class task3 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String c=input.next();
        String l=c.toUpperCase();
        boolean Isvowels=false;
        if(l.length()>1)
        {
            System.out.println("invalid enter");
        }
        else {
            if (l.equals("A") || l.equals("E") || l.equals("I") || l.equals("O") || l.equals("U")) {
                Isvowels = true;
                System.out.println("is char vowels ? " + Isvowels);
            } else {
                System.out.println("is char vowels ? " + Isvowels);
            }
        }



    }
}
