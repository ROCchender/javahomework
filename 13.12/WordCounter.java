import java.io.FileReader;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.HashSet;
import java.util.Set;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class WordCounter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("单词统计程序");
        System.out.println("=============");
        
        System.out.print("请输入文本文件路径: ");
        String filePath = scanner.nextLine();
        
        Map<String, Integer> wordCountMap = new HashMap<>();
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] words = line.split("\\s+|,|;|\\.|!|\\?|\\[|\\]|\\{|\\}|\\(|\\)|<|>|'|");
                
                for (String word : words) {
                    if (word.isEmpty()) continue;
                    word = word.toLowerCase().trim();
                    wordCountMap.put(word, wordCountMap.getOrDefault(word, 0) + 1);
                }
            }
            
            Set<String> repeatedWords = new HashSet<>();
            Set<String> uniqueWords = new HashSet<>();
            
            for (Map.Entry<String, Integer> entry : wordCountMap.entrySet()) {
                if (entry.getValue() > 1) {
                    repeatedWords.add(entry.getKey());
                } else {
                    uniqueWords.add(entry.getKey());
                }
            }
            
            System.out.println("\n统计结果:");
            System.out.println("=========");
            System.out.println("总单词数: " + wordCountMap.size());
            System.out.println("重复单词数: " + repeatedWords.size());
            System.out.println("不重复单词数: " + uniqueWords.size());
            
            System.out.println("\n重复的单词:");
            if (repeatedWords.isEmpty()) {
                System.out.println("  无重复单词");
            } else {
                for (String word : repeatedWords) {
                    System.out.println("  - " + word + " (出现" + wordCountMap.get(word) + "次)");
                }
            }
            
            System.out.println("\n不重复的单词:");
            if (uniqueWords.isEmpty()) {
                System.out.println("  无独特单词");
            } else {
                int count = 0;
                for (String word : uniqueWords) {
                    System.out.println("  - " + word);
                    count++;
                    if (count >= 10) {
                        System.out.println("  ... 还有" + (uniqueWords.size() - count) + "个单词");
                        break;
                    }
                }
            }
            
        } catch (IOException e) {
            System.out.println("文件读取错误: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}