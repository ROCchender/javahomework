import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

public class StringDescendingSorter {
    
    public static class StringDescendingComparator implements Comparator<String> {
        @Override
        public int compare(String s1, String s2) {
            return s2.compareTo(s1);
        }
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== 字符串降序排序程序 ===");
        
        System.out.print("请输入要排序的字符串数量：");
        int count = scanner.nextInt();
        scanner.nextLine();
        
        String[] strings = new String[count];
        
        for (int i = 0; i < count; i++) {
            System.out.print("请输入第" + (i + 1) + "个字符串：");
            strings[i] = scanner.nextLine();
        }
        
        System.out.println("\n=== 排序前 ===");
        System.out.println(Arrays.toString(strings));
        
        Comparator<String> comparator = new StringDescendingComparator();
        Arrays.sort(strings, comparator);
        
        System.out.println("\n=== 降序排序后 ===");
        System.out.println(Arrays.toString(strings));
        
        scanner.close();
    }
}