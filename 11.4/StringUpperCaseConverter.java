import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class StringUpperCaseConverter {
    public static void main(String[] args) {
        System.out.println("=== 11.4 字符串转大写的三种方法 ===");

        List<String> stringList = new ArrayList<>();
        stringList.add("hello");
        stringList.add("world");
        stringList.add("java");
        stringList.add("programming");
        stringList.add("arraylist");
        
        System.out.println("原始字符串列表：");
        System.out.println(stringList);
        
        // 方法1：通过索引循环访问
        System.out.println("\n1. 通过索引循环访问将字符串转换为大写：");
        List<String> method1List = new ArrayList<>(stringList); 
        for (int i = 0; i < method1List.size(); i++) {
            String original = method1List.get(i);
            String upperCase = original.toUpperCase();
            method1List.set(i, upperCase);
        }
        System.out.println(method1List);
        
        // 方法2：使用迭代器
        System.out.println("\n2. 使用迭代器将字符串转换为大写：");
        List<String> method2List = new ArrayList<>(stringList); 
        Iterator<String> iterator = method2List.iterator();
        int index = 0;
        while (iterator.hasNext()) {
            String original = iterator.next();
            String upperCase = original.toUpperCase();
            method2List.set(index, upperCase);
            index++;
        }
        System.out.println(method2List);
        
        // 方法3：调用replaceAll()方法
        System.out.println("\n3. 调用replaceAll()方法将字符串转换为大写：");
        List<String> method3List = new ArrayList<>(stringList); 
        method3List.replaceAll(s -> s.toUpperCase());
        System.out.println(method3List);
        
        System.out.println("\n=== 总结 ===");
        System.out.println("三种方法都成功将字符串转换为大写！");
    }
}