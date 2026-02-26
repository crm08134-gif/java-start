package loop.ex;

public class EvenEx {
    public static void main(String[] args) {
//        int num = 1, i = 1;
//        while (i <= 10) {
//            if (num % 2 == 0) {
//                System.out.println(num);
//                i++;
//            }
//            num++;
//        }
        int num = 2;
        for (int count = 1; count <= 10; count++) {
            System.out.println(num);
            num += 2;
        }
    }
}
