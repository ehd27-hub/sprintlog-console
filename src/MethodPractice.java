public class MethodPractice {

    public static void main(String[] args) {

        System.out.println("[1] 실행 순서");
        System.out.println("A");
        printBreak();
        System.out.println("C");

        System.out.println("[2] 값을 넘기기");
        printPlan("Java", 3);
        printPlan("Git", 1);

        System.out.println("[3] 값을 돌려받기");
        int focus = toMinutes(4);
        System.out.println("집중 시간: " + focus + "분");
        toMinutes(100);
        System.out.println("두 배: " + toMinutes(4) * 2 + "분");

        //별도의 함수 테스트
        int sum = calcTotal(100);
        System.out.println( "1~100 더하기 결과: "+sum);

    }

    public static void printBreak() {
        System.out.println("B - 5분 쉬기");
    }

    public static void printPlan(String subject, int count) {
        System.out.println(subject + " 뽀모도로 " + count + "번");
    }

    public static int toMinutes(int count) {
        return count * 25;
    }

    //별도로 만들어 보는 함수
    public static int calcTotal(int end) {
        int total = 0;
        for (int i = 0; i <= end ; i++) {
            total += i;
        }
        return total;
    }   //함수 만드는 TIP: mian 내부에 함수(); 를 먼저 친 다음 Alt+Enter로 해결방안의 ㅁ메서스 생성을 누른다(접근자 기본 명이 private라서 별도로 수정하는 거 추천)


}