public class UnionSchoolExample {
    public static void main(String[] args) {
        System.out.println("建中或北一女");
        System.out.println("P(建中∪北一女) = (J+B)/N");
        System.out.println("因為兩者互斥");
        System.out.println();

        int J = 100; // 建中學生人數
        int B = 50;  // 北一女學生人數
        int N = 200; // 總人數

        double pJ = (double) J / N;
        double pB = (double) B / N;
        double pUnion = (double) (J + B) / N;

        System.out.println("建中學生人數 J = " + J);
        System.out.println("北一女學生人數 B = " + B);
        System.out.println("總人數 N = " + N);
        System.out.println();
        System.out.println("P(建中) = " + pJ);
        System.out.println("P(北一女) = " + pB);
        System.out.println();
        System.out.println("P(建中∪北一女) = (J+B)/N = (" + J + "+" + B + ")/" + N + " = " + pUnion);
        System.out.println("因為互斥，P(建中∪北一女) = P(建中) + P(北一女) = " + pJ + " + " + pB + " = " + (pJ + pB));
        System.out.println("驗證：是否相等？ " + (Math.abs(pUnion - (pJ + pB)) < 1e-10));
    }
}