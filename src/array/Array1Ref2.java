package array;

public class Array1Ref2 {
    public static void main(String[] args) {

        int[] students;
        students = new int[5];

        students[0] = 90;
        students[1] = 80;
        students[2] = 70;
        students[3] = 60;
        students[4] = 50;

        for (int i = 0; i < students.length; i++){
            System.out.println("학생" + (i + 1) + " 점수: " + students[i]);
        }

//        System.out.println("학생 점수 " + student1);
//        System.out.println("학생 점수 " + student2);
//        System.out.println("학생 점수 " + student3);
//        System.out.println("학생 점수 " + student4);
//        System.out.println("학생 점수 " + student5);
    }
}
