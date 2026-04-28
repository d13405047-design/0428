public class SchoolExample {
    public static void main(String[] args) {
        System.out.println("學校例子");
        System.out.println("交大中：建中 J 人，北一女 B 人，總人數 N");
        System.out.println("P(建中) = J/N");
        System.out.println("P(北一女) = B/N");
        System.out.println();

        int J = 100; // 建中學生人數
        int B = 50;  // 北一女學生人數
        int N = 200; // 總人數

        double pJ = (double) J / N;
        double pB = (double) B / N;

        System.out.println("建中學生人數 J = " + J);
        System.out.println("北一女學生人數 B = " + B);
        System.out.println("總人數 N = " + N);
        System.out.println();
        System.out.println("P(建中) = J/N = " + J + "/" + N + " = " + pJ);
        System.out.println("P(北一女) = B/N = " + B + "/" + N + " = " + pB);
    }
}