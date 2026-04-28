public class TotalProbability {
    public static void main(String[] args) {
        System.out.println("全機率公式");
        System.out.println("P(A) = Σ P(A|Bi)P(Bi)");
        System.out.println();
        System.out.println("範例：工廠生產產品");
        System.out.println("事件 A：抽到次品");
        System.out.println("事件 B1：來自工廠 A（生產 60%）");
        System.out.println("事件 B2：來自工廠 B（生產 40%）");
        System.out.println();

        // 先驗機率 P(Bi)
        double pB1 = 0.6; // P(來自工廠 A)
        double pB2 = 0.4; // P(來自工廠 B)

        // 條件機率 P(A|Bi)
        double pAB1 = 0.05; // P(次品|工廠 A)
        double pAB2 = 0.10; // P(次品|工廠 B)

        // 全機率公式
        double pA = pAB1 * pB1 + pAB2 * pB2;

        System.out.println("P(B1) = " + pB1 + ", P(A|B1) = " + pAB1);
        System.out.println("P(B2) = " + pB2 + ", P(A|B2) = " + pAB2);
        System.out.println();
        System.out.println("P(A) = P(A|B1)P(B1) + P(A|B2)P(B2)");
        System.out.println("     = " + pAB1 + "*" + pB1 + " + " + pAB2 + "*" + pB2);
        System.out.println("     = " + (pAB1 * pB1) + " + " + (pAB2 * pB2));
        System.out.println("     = " + pA);
    }
}