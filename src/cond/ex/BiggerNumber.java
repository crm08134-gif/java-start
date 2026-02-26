package cond.ex;

public class BiggerNumber {
    public static void main(String[] args) {
        int a = 10, b = 20;

        int number = (a > b) ? a : b;
        System.out.println("더 큰 숫자는 " + number + "입니다.");
    }
}
