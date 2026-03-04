package module2;

import java.util.Scanner;

public class p2largeof3 {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("Enter first number");
        int a=sc.nextInt();
        System.out.println("Enter second number");
        int b=sc.nextInt();
        System.out.println("Enter third number");
        int d=sc.nextInt();

        if (( a > b ) && ( a > d)){
            System.out.println(a + " is greater");
        }
        else if (( b > a ) && ( b > d )){
            System.out.println(b + " is greater");
        }
        else {
            System.out.println(d + " is greater");
        }

    }
}
