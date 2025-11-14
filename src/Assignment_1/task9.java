package Assignment_1;

import java.util.Scanner;

public class task9 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int n1=input.nextInt();
        int n2=input.nextInt();
        int n3=input.nextInt();
        int max=0;
        int min=0;
        if(n1>n2&&n1>n3)
        {
            max=n1;
            if(n2<n3)
            {
                min=n2;
            }
            else
            {
                min=n3;
            }
        }
         if(n2>n1&&n2>n3)
        {
            max=n2;
            if(n1<n3)
            {
                min=n1;
             }
            else
            {
                min=n3;
            }
        }
         if(n3>n1&&n3>n2)
        {
            max=n3;
            if(n1<n2)
            {
                 min=n1;
            }
            else {
                min=n2;
            }
        }
         System.out.println("max = "+max+" min = "+min);
    }
}
