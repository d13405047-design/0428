public class ProbabilityDefinition {
    public static void main(String[] args) {
        int favorable = 5; // 事件 A 發生的個數
        int total = 2;     // 全部可能情況的個數

        System.out.println("機率的定義：機率表示某件事情發生的可能性");
        System.out.println("P(A) = 事件A發生的個數 / 全部可能情況");
        System.out.println();
        System.out.println("範例：事件 A 是從 5 個結果中選到 2 個成功結果");
        System.out.println("事件A發生的個數 = " + favorable);
        System.out.println("全部可能情況 = " + total);

        if (total == 0) {
            System.out.println("全部可能情況不能為 0");
        } else {
            double probability = (double) favorable / total;
            System.out.println("P(A) = " + favorable + " / " + total + " = " + probability);
        }
    }
}
