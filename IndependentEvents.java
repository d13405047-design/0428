import java.util.ArrayList;
import java.util.List;

public class IndependentEvents {
    public static void main(String[] args) {
        // 樣本空間：硬幣 (正面/反面) x 骰子 (1-6)
        List<String> sampleSpace = new ArrayList<>();
        String[] coins = {"正面", "反面"};
        String[] dice = {"1", "2", "3", "4", "5", "6"};

        for (String coin : coins) {
            for (String die : dice) {
                sampleSpace.add(coin + "," + die);
            }
        }

        System.out.println("獨立事件");
        System.out.println("若 A、B 獨立：");
        System.out.println("P(A∩B) = P(A)P(B)");
        System.out.println("且 P(A|B) = P(A)");
        System.out.println();
        System.out.println("範例：硬幣擲正面（事件 A），骰子點數偶數（事件 B）");
        System.out.println("樣本空間大小 n(S) = " + sampleSpace.size());

        // 事件 A：硬幣正面
        int nA = 0;
        for (String outcome : sampleSpace) {
            if (outcome.startsWith("正面")) {
                nA++;
            }
        }

        // 事件 B：骰子偶數
        int nB = 0;
        for (String outcome : sampleSpace) {
            String die = outcome.split(",")[1];
            int num = Integer.parseInt(die);
            if (num % 2 == 0) {
                nB++;
            }
        }

        // 事件 A∩B：硬幣正面且骰子偶數
        int nAB = 0;
        for (String outcome : sampleSpace) {
            if (outcome.startsWith("正面")) {
                String die = outcome.split(",")[1];
                int num = Integer.parseInt(die);
                if (num % 2 == 0) {
                    nAB++;
                }
            }
        }

        int nS = sampleSpace.size();
        double pA = (double) nA / nS;
        double pB = (double) nB / nS;
        double pAB = (double) nAB / nS;
        double pA_times_pB = pA * pB;
        double pAB_cond = (pB == 0) ? 0 : pAB / pB; // P(A|B)

        System.out.println("n(A) = " + nA + ", P(A) = " + pA);
        System.out.println("n(B) = " + nB + ", P(B) = " + pB);
        System.out.println("n(A∩B) = " + nAB + ", P(A∩B) = " + pAB);
        System.out.println();
        System.out.println("P(A)P(B) = " + pA + " * " + pB + " = " + pA_times_pB);
        System.out.println("P(A∩B) = " + pAB + "，是否等於 P(A)P(B)？ " + (Math.abs(pAB - pA_times_pB) < 1e-10));
        System.out.println();
        System.out.println("P(A|B) = P(A∩B)/P(B) = " + pAB + " / " + pB + " = " + pAB_cond);
        System.out.println("P(A|B) = " + pAB_cond + "，是否等於 P(A) = " + pA + "？ " + (Math.abs(pAB_cond - pA) < 1e-10));
    }
}