import java.util.Arrays;
import java.util.List;

public class ComplementaryEvent {
    public static void main(String[] args) {
        List<String> students = Arrays.asList("小明（北一）", "小華（建中）", "小美（建中）", "小強（市立）");

        System.out.println("補事件");
        System.out.println("P(A^c) = 1 - P(A)");
        System.out.println("例如：不是建中的機率");
        System.out.println();
        System.out.println("樣本空間 S = " + students);
        System.out.println("事件 A = 抽到建中學生");

        int nA = 0;
        for (String student : students) {
            if (student.contains("建中")) {
                nA++;
            }
        }

        int nS = students.size();
        double pA = (double) nA / nS;
        double pAc = 1 - pA;

        System.out.println("n(A) = " + nA);
        System.out.println("n(S) = " + nS);
        System.out.println("P(A) = " + nA + " / " + nS + " = " + pA);
        System.out.println("P(A^c) = 1 - P(A) = 1 - " + pA + " = " + pAc);
    }
}