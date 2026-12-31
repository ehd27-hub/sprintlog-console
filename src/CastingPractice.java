/*
 * 형변환 연습 파일 — 정수 나눗셈, 형변환 위치, 소수점 버림, 자동 변환.
 */
public class CastingPractice {
    public static void main(String[] args) {
        int studied = 90;
        int goal = 120;
        System.out.println("90 / 120 = " + (studied / goal));
        System.out.println("(double) 90 / 120 = " + ((double) studied / goal)); //double화 먼저 하고 나눔
        System.out.println("(double) (90 / 120) = " + ((double) (studied / goal))); //int 먼저 계산되어서 0이 되고 double화
        System.out.println("(int) 3.99 = " + (int) 3.99); //소수점이 빠져 나감
        long widened = studied;
        System.out.println("int → long 자동 변환: " + widened);


        // 강제 형 변환 (down casting)
        // up casting의 경우는 프로모션? 체스와 같은 명칭
        double pi = 3.14;
        int num = (int)pi;
        // (int)없이는 int < double 이라서 큰 그릇을 작은 그슬에 넣는 판정이라 불가능

    }
}