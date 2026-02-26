package scanner;

import java.util.Scanner;

public class Scanner3 {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int num1 = scanner.nextInt();
        int num2 = scanner.nextInt();

        if (num1 > num2) {
            int temp = num1;
            System.out.println(temp);
        } else if (num1 < num2) {
            int temp = num2;
            System.out.println(temp);
        } else {
            System.out.println("두 숫자 같음");
        }


    }
}
