package Assignment_1;

import java.util.Scanner;

public class tash11 {
    public static void main(String[] args) {
         int positive=0;
        int Negitive=0;
        Scanner input=new Scanner(System.in);
        for(int i=0;i<6;i++)
        {
           int num= input.nextInt();
           if(num>0)
           {
               positive+=num;
           }
           else {
               Negitive+=num;
           }
        }
        System.out.println("sum of positive number is : "+positive);
        System.out.println("sum of Negitive number is : "+Negitive);

    }
}
