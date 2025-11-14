package Assignment_1;

import java.util.Scanner;
import java.util.*;

public class task13 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        double radius= input.nextDouble();
        double pi=Math.PI;
        if(radius>=0)
        {
            System.out.println("Area = "+(pi*radius*radius));
        }
    }
}
