//import java.util.Arrays;

import java.util.Scanner;

public class SprintLogApp {
    public static void main(String[] args) {
        int dailyGoalMinutes = 120; // 하루 목표 학습 시간(분)

        Scanner sc = new Scanner(System.in); //입력창 생성

        int totalMinutes = 0;       // 오늘 기록한 학습 시간 합계
        int recordCount = 0;

        // 기록 하나 = 다섯 배열의 같은 번호 칸
        int maxRecords = 10;
        String[] titles = new String[maxRecords];
        int[] typeCodes = new int[maxRecords];
        int[] studyMinutes = new int[maxRecords];
        char[] focusGrades = new char[maxRecords];
        boolean[] publicFlags = new boolean[maxRecords];
        String[] dayNames = {"월", "화", "수", "목", "금", "토", "일"};
        int[][] weeklyMinutes = {
                {60, 90, 0, 45, 120, 30, 0},
                {0, 0, 0, 0, 0, 0, 0}
        };

        System.out.println("=== SprintLog ===");

        int today;

        do {
            System.out.print("오늘 요일(1 월 ~ 7 일): ");
            today = Integer.parseInt(sc.nextLine());
        } while (today < 1 || today > 7);

        while (true) {

            printMenu();
            int menu = Integer.parseInt(sc.nextLine());

            //메뉴 보여주기
            if (menu == 0) {
                System.out.println("오늘 수고하셨습니다.");
                break;
            }
            //기능 설명


            switch (menu) {
                case 1 -> {
                    if (recordCount == titles.length) {
                        System.out.println("기록은 " + titles.length + "개까지만 담을 수 있습니다.");
                        continue;
                    }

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

//                    String typeName = switch (typeCode) {
//                        case 1 -> "강의";
//                        case 2 -> "실습";
//                        case 3 -> "독서";
//                        default -> "기타";
//                    };


                    titles[recordCount] = title;
                    typeCodes[recordCount] = typeCode;
                    studyMinutes[recordCount] = minutes;
                    focusGrades[recordCount] = focusGrade;
                    publicFlags[recordCount] = isPublic;


                    totalMinutes += minutes;
                    recordCount++;


                    //출력
                    System.out.println();
                    System.out.println("[기록 완료]");
                    System.out.println("내용: " + title);
                    System.out.println("종류: " + getTypeName(typeCode));
                    System.out.printf("학습 시간: %s (%s)\n", formatMinutes(minutes), getStudyLevel(minutes));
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
                    printSummary(studyMinutes, recordCount,dailyGoalMinutes);
                }
                case 3 -> {
                    if (recordCount == 0) {
                        System.out.println("아직 오늘 기록이 없습니다.");
                        continue;
                    }

                    System.out.println();
                    System.out.println("[기록 목록]");
                    for (int i = 0; i < recordCount; i++) {
                        System.out.printf("%d. [%s] %s - %d분 (집중도: %C)", i + 1, getTypeName(typeCodes[i]), titles[i], studyMinutes[i], focusGrades[i]);

                        if (publicFlags[i]) {
                            System.out.print(" 공개");
                        }
                        System.out.println();
                    }
                }
                case 4 -> {
                    weeklyMinutes[1][today - 1] = totalMinutes;
                    System.out.println();
                    System.out.println("[주간 학습표(분)]");
                    for (String dayName : dayNames) {
                        System.out.print("\t" + dayName);
                    }
                    System.out.println("\t함계");
                    for (int week = 0; week < weeklyMinutes.length; week++) {
                        if (week == 0) {
                            System.out.println("지난주");
                        } else {
                            System.out.println("이번주 ");
                        }
                        int weekTotal = 0;
                        for (int dayMinutes : weeklyMinutes[week]) {    //배열 안에 배열
                            System.out.print("\t" + dayMinutes);
                            weekTotal += dayMinutes;
                        }
                        System.out.println("\t" + weekTotal);
                    }
                }
                default -> System.out.println("없는 메뉴입니다. 다시 골라 주세요.");
            }


            try {       //딜레이? cpu와 메모리 점유율을 위한 안정 장치 + 인텔리제이가 제시하는 오류코드
                Thread.sleep(10);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

    // 메서드가 main에 활용된 위치를 볼려면 마우스 커서를 갖다 된 다음 Ctrl+B 를 하면 된다
    // 반대로 main에서 함수를 누르면 메서드로 이동 된다
    public static void printMenu() {
        System.out.println();
        System.out.println("1. 학습 기록 추가");
        System.out.println("2. 오늘 요약 보기");
        System.out.println("3. 기록 목록 보기");
        System.out.println("4. 주간 학습표 보기");
        System.out.println("0. 종료");
        System.out.print("메뉴를 고르세요: ");
    }

    static String getTypeName(int typeCode) {
        return switch (typeCode) {
            case 1 -> "강의";
            case 2 -> "실습";
            case 3 -> "독서";
            default -> "기타";
        };
    }

    static String getStudyLevel(int minutes) {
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
        return studyLevel;
    }

    static String formatMinutes(int minutes) {
        return minutes / 60 + "시간 " + minutes % 60 + "분";
    }

    static int sum(int[] values, int count) {
        int total = 0;
        for (int i = 0; i < count; i++) {
            total += values[i];
        }
        return total;
    }

    static void printSummary(int[] studyMinutes, int recordCount, int dailyGoalMinutes){

        if (recordCount == 0) {
            System.out.println("오늘 기록이 없습니다");
        } else {
            double achievementRate = (double) dailyGoalMinutes / dailyGoalMinutes * 100;

            int filled = dailyGoalMinutes * 10 / dailyGoalMinutes; // 10칸 중 채울 칸 수
            if (filled > 10) {
                filled = 10;
            }

            System.out.println();
            System.out.println("[오늘 요약]");
            System.out.println("기록 수: " + recordCount + "개");
            System.out.printf("총 학습 시간: %s\n", formatMinutes(dailyGoalMinutes));

            System.out.printf("목표 달성률: %.1f%%%n", achievementRate);
            for (int i = 0; i < 10; i++) {
                if (i < filled) {
                    System.out.print("■");
                } else {
                    System.out.print("□");
                }
            }


            if (dailyGoalMinutes >= dailyGoalMinutes) {
                System.out.println("목표 달성! 오늘 목표를 채웠어요.");
            } else {
                System.out.println("목표까지 남은 시간: " + (dailyGoalMinutes - dailyGoalMinutes) + "분");
            }
        }
    }

}