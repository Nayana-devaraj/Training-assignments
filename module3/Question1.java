package module3;

import java.util.Scanner;

public class Question1 {
    static int square(int n)
    {
        return n*n;
    }
    public static void main(String [] args) {
        Question1 ob=new Question1();
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        System.out.println(square(n));
    }

}
