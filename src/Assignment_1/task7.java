package Assignment_1;

import java.util.Scanner;

public class task7 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        int weight= input.nextInt();
        if(weight!=2&&weight!=0&&weight%2==0)
        {
            System.out.println("Yes");
        }
        else
        {
            System.out.println("No");
        }
    }
}
