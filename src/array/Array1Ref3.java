package array;

public class Array1Ref3 {
    public static void main(String[] args) {

        int[] students = new int[]{90, 80, 70, 60, 50};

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

