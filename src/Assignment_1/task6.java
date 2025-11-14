package Assignment_1;

import java.util.Scanner;

public class task6 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        String grade= input.next();
        switch (grade)
        {
            case "A":
                System.out.println("mark in range 80 to 100");
            break;
            case "B":
                System.out.println("mark in range 60 to 80");
            break;
            case "C":
                System.out.println("mark in range 40 to 60");
            break;
            case "F":
                System.out.println("mark in range 0 to 40");
            break;

            default:
                System.out.println("invlid enter");
                break;



        }
    }
}
