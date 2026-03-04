package module1;

public class p5swapnumbers {
    public static void main(String[] args) {
        int a, b, c;
        a = 10;
        b = 20;
        c = a;
        a = b;
        b = c;

        //2nd using arithmetic operator(without using 3rd variable
        a = a + b;
        b = a - b;
        a = a - b;

        System.out.println("After swapping"+a+" "+b);
    }
}
