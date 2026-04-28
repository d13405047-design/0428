import java.util.Arrays;
import java.util.List;

public class EventExample {
    public static void main(String[] args) {
        List<String> students = Arrays.asList("小明（北一）", "小華（建中）", "小美（建中）", "小強（市立）");

        System.out.println("事件（Event）");
        System.out.println("A：我們關心的事件");
        System.out.println("例如：抽到建中學生");
        System.out.println();
        System.out.println("樣本空間 S = " + students);
        System.out.println("事件 A = 抽到建中學生");
        System.out.println();

        System.out.println("符合事件 A 的結果：");
        for (String student : students) {
            if (student.contains("建中")) {
                System.out.println("- " + student);
            }
        }
    }
}
