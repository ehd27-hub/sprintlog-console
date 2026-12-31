import java.util.Arrays;
import java.util.Scanner;

public class SprintLogApp {
    public static void main(String[] args) {
        int dailyGoalMinutes = 120; // 하루 목표 학습 시간(분)

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SprintLog ===");
        System.out.println("오늘 공부한 내용: ");
        String title = sc.nextLine();
        System.out.print("기록 종류 (1. 강의, 2. 실습, 3. 독서)");
        int typrCode = sc.nextInt();
        System.out.print("학습 시간(분): ");
        int minutes = sc.nextInt();

        // 오늘의 학습 기록 하나
        //String title = "Java 변수와 자료형";
        int typeCode = 1; // 1 강의, 2 실습, 3 독서
        //int minutes = 90;
        char focusGrade = 'B';
        boolean isPublic = true;

        // 계산
        int hours = minutes / 60;                              // ① 산술
        int restMinutes = minutes % 60;                        // ① 산술
        int remainingMinutes = dailyGoalMinutes - minutes;     // ① 산술
        double achievmentRate = (double)minutes/dailyGoalMinutes * 100;      // 달성률
        boolean goalAchieved = minutes >= dailyGoalMinutes;    // ② 비교
        boolean deepFocusDay = goalAchieved && focusGrade == 'A';  // ③ 논리
        boolean needsReview = !goalAchieved || focusGrade == 'C';  // ③ 논리

        // 출력
        System.out.println("=== SprintLog ===");





    }

}