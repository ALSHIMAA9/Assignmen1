package Assignment_1;

import java.util.Scanner;

public class task2 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int num=input.nextInt();
        if(num==3||num==4||num==5)
        {
            System.out.println("Spring");
        }
       else  if(num==6||num==7||num==8)
        {
            System.out.println("Summer");
        }
        else  if(num==9||num==10||num==11)
        {
            System.out.println("Autumn");
        }
        else  if(num==12||num==1||num==2)
        {
            System.out.println("winter");
        }
        else
        {
            System.out.println("invalid number");
        }
    }
}
