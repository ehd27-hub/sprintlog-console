//import java.util.Arrays;

import java.util.Scanner;

public class SprintLogApp {
    public static void main(String[] args) {
        int dailyGoalMinutes = 120; // 하루 목표 학습 시간(분)
        int totalMinutes = 0;       // 오늘 기록한 학습 시간 합계
        int recordCount = 0;


        Scanner sc = new Scanner(System.in);


        while (true) {
            System.out.println();
            System.out.println("1. 학습 기록 추가");
            System.out.println("2. 오늘 요약 보기");
            System.out.println("0. 종료");
            System.out.print("메뉴를 고르세요: ");
            int menu = Integer.parseInt(sc.nextLine());

            //메뉴 보여주기
            if (menu == 0) {
                System.out.println("오늘 수고하셨습니다.");
                break;
            }
            //기능 설명


            switch (menu) {
                case 1 -> {
                    System.out.println("=== SprintLog ===");
                    System.out.println("오늘 공부한 내용: ");
                    String title = sc.nextLine();
                    System.out.print("기록 종류 (1. 강의, 2. 실습, 3. 독서): ");
                    int typeCode = Integer.parseInt(sc.nextLine());
                    System.out.print("학습 시간(분): ");
                    int minutes = Integer.parseInt(sc.nextLine());
                    if (minutes <= 0) {
                        System.out.println("학습시간이 1붕 이상이어야 합니다");
                        continue;
                    }

                    String gradeInput;
                    do {
                        System.out.print("집중도(A,B,C): ");
                        gradeInput = sc.nextLine();
                    } while (!gradeInput.equals("A") && !gradeInput.equals("B") && !gradeInput.equals("C"));
                    char focusGrade = gradeInput.charAt(0);

                    System.out.print("공개할까요?(true,false): ");
                    boolean isPublic = Boolean.parseBoolean(sc.nextLine());

                    int hours = minutes / 60;                              // ① 산술
                    int restMinute1s = minutes % 60;                        // ① 산술


                    //계산
//                    int remainingMinutes = dailyGoalMinutes - minutes;     // ① 산술
                    double achievementRate = (double) minutes / dailyGoalMinutes * 100;      // 달성률
                    boolean goalAchieved = minutes >= dailyGoalMinutes;    // ② 비교
                    boolean deepFocusDay = goalAchieved && focusGrade == 'A';  // ③ 논리
                    boolean needsReview = !goalAchieved || focusGrade == 'C';  // ③ 논리

                    String typeName = switch (typeCode) {
                        case 1 -> "강의";
                        case 2 -> "실습";
                        case 3 -> "독서";
                        default -> "기타";
                    };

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


                    totalMinutes += minutes;
                    recordCount++;


                    //출력
                    System.out.println();
                    System.out.println("[기록 완료]");
                    System.out.println("내용: " + title);
                    System.out.println("종류: " + typeName);
                    System.out.printf("학습 시간: %d시간 %d분 (%s)\n", hours, restMinute1s, studyLevel);
                    System.out.println("집중도: " + focusGrade);

                    if (isPublic) {
                        if (focusGrade == 'A' && minutes >= 60) {     //중첩 if문
                            System.out.println("공개: 예 (추천 기록)");
                        } else {
                            System.out.println("공개: 예");
                        }
                    } else {
                        System.out.println("공개: 아니오");
                    }
                    System.out.printf("목표 달성률: %.1f%%%n", achievementRate);

                    if (goalAchieved) {
                        System.out.println("목표 달성");
                    } else {
                        System.out.println("목표까지 남은 시간: " + restMinute1s + "븐");
                    }
                    if (focusGrade == 'C' || minutes < 30) {
                        System.out.println("복습 추천: 내일 다시");
                    }

                }
                case 2 -> {
                    if (recordCount == 0) {
                        System.out.println("오늘 기록이 없습니다");
                    } else {
                        double achievementRate = (double) totalMinutes / dailyGoalMinutes * 100;

                        int filled = totalMinutes * 10 / dailyGoalMinutes; // 10칸 중 채울 칸 수
                        if (filled > 10) {
                            filled = 10;
                        }

                        System.out.println();
                        System.out.println("[오늘 요약]");
                        System.out.println("기록 수: " + recordCount + "개");
                        System.out.printf("총 학습 시간: %d시간 %d분\n", totalMinutes / 60, totalMinutes % 60);

                        System.out.printf("목표 달성률: %.1f%%%n", achievementRate);
                        for (int i = 0; i < 10; i++) {
                            if (i < filled) {
                                System.out.print("■");
                            } else {
                                System.out.print("□");
                            }
                        }


                        if (totalMinutes >= dailyGoalMinutes) {
                            System.out.println("목표 달성! 오늘 목표를 채웠어요.");
                        } else {
                            System.out.println("목표까지 남은 시간: " + (dailyGoalMinutes - totalMinutes) + "분");
                        }
                    }

                }
                default -> System.out.println("없는 메뉴입니다. 다시 골라 주세요.");
            }


            try {       //딜레이?
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }


//        System.out.println("목표 달성: " + goalAchieved);
//        System.out.println("목표까지 남은 시간: " + remainingMinutes + "분");
//        System.out.println("몰입한 날: " + deepFocusDay);
//        System.out.println("복습 필요: " + needsReview);

//        // 1~10까지 합산
//        int total = 0;
//        for (int i = 1; i < 10; i++) {
//            // total  = total + i;
//            total += i;
//        }



    }

}