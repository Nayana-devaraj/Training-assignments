package module2;
import java.util.Scanner;
public class p3leapyear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int year = sc.nextInt();
        boolean isLeap = false;
        if (year % 4==0 ){
            if (year % 100 != 0){
                if(year % 400==0){
                    isLeap = true;
                }
                else {
                    isLeap = false;
                }
            }else {
                isLeap = true;
            }
        } else {
            isLeap = false;
        }
        if(isLeap) {
            System.out.println(year + " is leap a year");
        }else {
            System.out.println(year + " is not leap year");
        }
    }

    }
