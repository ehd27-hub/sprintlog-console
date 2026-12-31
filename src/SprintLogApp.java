//import java.util.Arrays;

import java.util.Scanner;

public class SprintLogApp {
    public static void main(String[] args) {
        int dailyGoalMinutes = 120; // 하루 목표 학습 시간(분)

        Scanner sc = new Scanner(System.in);

        System.out.println("=== SprintLog ===");
        System.out.println("오늘 공부한 내용: ");
        String title = sc.nextLine();
        System.out.print("기록 종류 (1. 강의, 2. 실습, 3. 독서): ");
        int typeCode = Integer.parseInt(sc.nextLine());
        System.out.print("학습 시간(분): ");
        int minutes = Integer.parseInt(sc.nextLine());
        // sc.nextLine();
        System.out.print("집중도(A,B,C): ");
        char focusGrade = sc.nextLine().charAt(0);
        System.out.print("공개할까요?(true,false): ");
        boolean isPublic = sc.nextBoolean();


        // 오늘의 학습 기록 하나
        //String title = "Java 변수와 자료형";
        // int typeCode = 1; // 1 강의, 2 실습, 3 독서
        // int minutes = 90;
        // char focusGrade = 'B';
        // boolean isPublic = true;

        // 계산
        int hours = minutes / 60;                              // ① 산술
        int restMinutes = minutes % 60;                        // ① 산술

        String typeName = switch (typeCode) {
            case 1 -> "강의";
            case 2 -> "실습";
            case 3 -> "독서";
            default -> "기타";
        };


//      ### switch 괄호 안에는 정수(int), char, 문자열, enum 타입만 들어갈 수 있음(중요)


//        switch (typeCode) {
//            case 1:
//                typeName = "강의";
//                break;
//            // 스위치 탈출
//            case 2:
//                typeName = "실습";
//                break;
//            case 3:
//                typeName = "독서";
//                break;
//            default:
//                typeName = "기타";
//        }


        int remainingMinutes = dailyGoalMinutes - minutes;     // ① 산술
        double achievementRate = (double) minutes / dailyGoalMinutes * 100;      // 달성률
        boolean goalAchieved = minutes >= dailyGoalMinutes;    // ② 비교
        boolean deepFocusDay = goalAchieved && focusGrade == 'A';  // ③ 논리
        boolean needsReview = !goalAchieved || focusGrade == 'C';  // ③ 논리

        String studyLevel;
        if (minutes >= 120) {        // 단계별 조건문
            studyLevel = "집중 학습";
        } else if (minutes >= 60) {
            studyLevel = "충분한 학습";
        } else if (minutes >= 30) {
            studyLevel = "짧은 학습";
        } else {
            studyLevel = "맛보기 학습";
        }

        // 출력
        //System.out.println("=== SprintLog ===");

        System.out.println();
        System.out.println("[오늘의 기록]");
        System.out.println("내용: " + title);
        System.out.println("종류 코드: " + typeName);
//        System.out.println("학습 시간: " + hours + "시간 " + restMinutes + "분 (" + studyLevel + ")");
        System.out.printf("학습 시간: %d시간 %d분 (%s)\n", hours, remainingMinutes, studyLevel);
        System.out.println("집중도: " + focusGrade);
        //System.out.println("공개: " + isPublic);
        if (isPublic) {
            if (focusGrade == 'A' && minutes >= 60) {     //중첩 if문
                System.out.println("공개: 예 (추천 기록)");
            } else {
                System.out.println("공개: 예");
            }   // ### ctrl+alt+l 자동 정렬 ###
        } else {
            System.out.println("공개: 아니오");
        }
        System.out.printf("목표 달성률: %.1f%%%n", achievementRate);
        if (goalAchieved) {
            System.out.println("목표 달성");
        } else {
            System.out.println("목표까지 남은 시간: " + remainingMinutes + "븐");
        }
        if (focusGrade == 'C' || minutes < 30) {
            System.out.println("복습 추천: 내일 다시");
        }
//        System.out.println("목표 달성: " + goalAchieved);
//        System.out.println("목표까지 남은 시간: " + remainingMinutes + "분");
//        System.out.println("몰입한 날: " + deepFocusDay);
//        System.out.println("복습 필요: " + needsReview);

        // 1~10까지 합산
        int total = 0;
        for (int i = 1; i < 10; i++) {
            total += i;
        }


    }

}