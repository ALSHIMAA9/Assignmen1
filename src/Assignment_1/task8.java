package Assignment_1;

import java.util.Scanner;

public class task8 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        double n1= input.nextDouble();
        double n2= input.nextDouble();
        double n3= input.nextDouble();
        if(n1<n2&&n1<n3)
        {
             System.out.println(n1);
             if(n2<n3)
             {
                 System.out.println(n2);
                 System.out.println(n3);
             }
             else
             {
                 System.out.println(n3);
                 System.out.println(n2);
             }
        }
        else if(n2<n1&&n2<n3)
        {
            System.out.println(n2);
            if(n1<n3)
            {
                System.out.println(n1);
                System.out.println(n3);
            }
            else
            {
                System.out.println(n3);
                System.out.println(n1);
            }
        }
        else
        {
            System.out.println(n3);
            if(n1<n2)
            {
                System.out.println(n1);
                System.out.println(n2);
            }
            else
            {
                System.out.println(n2);
                System.out.println(n1);
            }
        }
    }
}
