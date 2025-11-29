import java.util.*;
public class L3_HW {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a 3-digit number:");
        int number = sc.nextInt();
        int reversedNumber = 0;
        while(number > 0){
            int digit = number % 10;
            reversedNumber = reversedNumber * 10 + digit;
            number = number / 10;
        }
        System.out.println("Reversed Number: " + reversedNumber);
        sc.close();
    }
}
