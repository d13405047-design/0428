import java.util.Arrays;
import java.util.List;

public class ConditionalProbability {
    public static void main(String[] args) {
        List<String> students = Arrays.asList("小明（北一，男生）", "小華（建中，男生）", "小美（建中，女生）", "小強（市立，男生）");

        System.out.println("條件機率");
        System.out.println("P(A|B) = P(A∩B) / P(B)");
        System.out.println("意思：已知 B 發生，A 的機率");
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

        double pAB_cond = (pB == 0) ? 0 : pAB / pB; // P(A|B)

        System.out.println("n(A) = " + nA + ", P(A) = " + pA);
        System.out.println("n(B) = " + nB + ", P(B) = " + pB);
        System.out.println("n(A∩B) = " + nAB + ", P(A∩B) = " + pAB);
        System.out.println();
        System.out.println("條件機率 P(A|B) = P(A∩B) / P(B) = " + pAB + " / " + pB + " = " + pAB_cond);
        System.out.println("意思：已知抽到女生（事件 B），抽到建中學生（事件 A）的機率為 " + pAB_cond);
    }
}