package cond.ex;

public class RecommendationEx {
    public static void main(String[] args) {
        double rating = 7.5;

        if (rating <= 9 && rating > 8) {
            System.out.println("'어바웃타임'을 추천합니다.");
        } else if (rating <= 8 && rating > 7) {
            System.out.println("'어바웃타임'을 추천합니다." + "'토이 스토리'를 추천합니다.");
        } else if (rating < 7) {
            System.out.println("'어바웃타임'을 추천합니다." + "'토이 스토리'를 추천합니다." + "'고질라'를 추천합니다.");
        }
    }

}
