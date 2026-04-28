import java.util.Arrays;
import java.util.List;

public class UnionEvent {
    public static void main(String[] args) {
        List<String> students = Arrays.asList("小明（北一，男生）", "小華（建中，男生）", "小美（建中，女生）", "小強（市立，男生）");

        System.out.println("聯集（OR）");
        System.out.println("P(A∪B) = P(A) + P(B) - P(A∩B)");
        System.out.println("若互斥：P(A∪B) = P(A) + P(B)");
        System.out.println();
        System.out.println("樣本空間 S = " + students);
        System.out.println("事件 A = 抽到建中學生");
        System.out.println("事件 B = 抽到女生");

        int nA = 0, nB = 0, nAB = 0;
        for (String student : students) {
            boolean isA = student.contains("建中");
            boolean isB = student.contains("女生");

            if (isA) nA++;
            if (isB) nB++;
            if (isA && isB) nAB++;
        }

        int nS = students.size();
        double pA = (double) nA / nS;
        double pB = (double) nB / nS;
        double pAB = (double) nAB / nS;
        double pUnion = pA + pB - pAB;

        System.out.println("n(A) = " + nA + ", P(A) = " + pA);
        System.out.println("n(B) = " + nB + ", P(B) = " + pB);
        System.out.println("n(A∩B) = " + nAB + ", P(A∩B) = " + pAB);
        System.out.println("P(A∪B) = P(A) + P(B) - P(A∩B) = " + pA + " + " + pB + " - " + pAB + " = " + pUnion);

        if (pAB == 0) {
            System.out.println("事件 A 和 B 互斥，P(A∪B) = P(A) + P(B) = " + (pA + pB));
        } else {
            System.out.println("事件 A 和 B 不互斥，需減去交集部分");
        }
    }
}