public class BasicFormula {
    public static void main(String[] args) {
        int nA = 2; // 事件 A 的結果數量
        int nS = 5; // 樣本空間 S 的總結果數量

        System.out.println("基本公式");
        System.out.println("P(A) = n(A) / n(S)");
        System.out.println("口訣：我要的 / 全部的");
        System.out.println();
        System.out.println("事件 A 的數量 n(A) = " + nA);
        System.out.println("樣本空間 S 的總數 n(S) = " + nS);

        if (nS == 0) {
            System.out.println("n(S) 不能為 0");
        } else {
            double probability = (double) nA / nS;
            System.out.println("P(A) = " + nA + " / " + nS + " = " + probability);
        }
    }
}
