package Assignment_1;

import java.util.Scanner;

public class task4 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("please enter first number");
        int n1= input.nextInt();
        System.out.println("please enter your opertion");
        String op = input.next();
        System.out.println("please enter second number");
        int n2= input.nextInt();
        if(op.equals("+"))
        {
            System.out.println(n1 +" + "+n2+" = "+(n1+n2));
        }
        else if(op.equals("-"))
        {
            System.out.println(n1 +" - "+n2+" = "+(n1-n2));
        }
        else if(op.equals("*"))
        {
            System.out.println(n1 +" * "+n2+" = "+(n1*n2));
        }
        else if(op.equals("/"))
        {
            if(n2!=0)
            {
                System.out.println(n1 +" / "+n2+" = "+(n1/n2));
            }
            else {
                System.out.println("must be Second number greatar than 0");
            }

        }
        else {
            System.out.println("Invlid enter");
        }
    }
}
