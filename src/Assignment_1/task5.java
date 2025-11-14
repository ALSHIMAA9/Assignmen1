package Assignment_1;

import java.util.Scanner;

public class task5 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        if(num>=0)
        {
            System.out.println("the number is positive");
        }
        else {
            System.out.println("the number is negative");
        }
    }
}
