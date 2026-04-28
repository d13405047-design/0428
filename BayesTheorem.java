public class BayesTheorem {
    public static void main(String[] args) {
        System.out.println("貝氏定理");
        System.out.println("P(A|B) = P(B|A)P(A) / P(B)");
        System.out.println("用途：已知結果，反推原因");
        System.out.println();
        System.out.println("範例：醫學檢驗");
        System.out.println("事件 A：有疾病");
        System.out.println("事件 B：檢驗陽性");
        System.out.println();

        // 先驗機率
        double pA = 0.01; // P(有疾病)
        double pNotA = 1 - pA; // P(沒有疾病)

        // 似然機率
        double pBA = 0.99; // P(陽性|有疾病)
        double pBNotA = 0.05; // P(陽性|沒有疾病)

        // 邊際機率 P(B)
        double pB = pBA * pA + pBNotA * pNotA;

        // 後驗機率 P(A|B)
        double pAB = (pBA * pA) / pB;

        System.out.println("先驗機率 P(A) = P(有疾病) = " + pA);
        System.out.println("似然機率 P(B|A) = P(陽性|有疾病) = " + pBA);
        System.out.println("P(B|¬A) = P(陽性|沒有疾病) = " + pBNotA);
        System.out.println();
        System.out.println("邊際機率 P(B) = P(B|A)P(A) + P(B|¬A)P(¬A) = " + pBA + "*" + pA + " + " + pBNotA + "*" + pNotA + " = " + pB);
        System.out.println();
        System.out.println("後驗機率 P(A|B) = P(B|A)P(A) / P(B) = " + pBA + "*" + pA + " / " + pB + " = " + pAB);
        System.out.println("用途：已知檢驗陽性（結果），反推實際有疾病的機率為 " + String.format("%.4f", pAB) + "（約 " + String.format("%.1f", pAB * 100) + "%）");
    }
}