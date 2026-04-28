import java.util.Arrays;
import java.util.List;

public class SampleSpace {
    public static void main(String[] args) {
        List<String> students = Arrays.asList("小明", "小華", "小美", "小強");

        System.out.println("樣本空間（Sample Space）");
        System.out.println("S：所有可能結果的集合");
        System.out.println("例如：抽一位學生，所有學生就是樣本空間");
        System.out.println();
        System.out.println("樣本空間 S = " + students);
        System.out.println("樣本空間大小 = " + students.size());
        System.out.println();
        System.out.println("從樣本空間中抽一位學生，可能結果有：");

        for (String student : students) {
            System.out.println("- " + student);
        }
    }
}
