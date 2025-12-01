import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.*;
import java.util.*;
import java.util.concurrent.*;

public class WordFrequencyCalculator {
    public static void main(String[] args) {
        // 要搜索的单词
        String word = "java";
        
        // 指定一组文件路径
        Set<Path> paths = new HashSet<>();
        
        try {
            // 创建测试文件
            createTestFiles();
            
            // 添加测试文件到路径集合
            paths.add(Paths.get("test1.txt"));
            paths.add(Paths.get("test2.txt"));
            paths.add(Paths.get("test3.txt"));
            
            // 创建任务列表
            List<Callable<Integer>> tasks = new ArrayList<>();
            
            // 为每个文件创建一个Callable任务
            for (Path p : paths) {
                final Path currentPath = p;
                tasks.add(() -> countWordInFile(currentPath, word));
            }
            
            // 创建线程池
            ExecutorService executor = Executors.newFixedThreadPool(3);
            
            try {
                // 提交所有任务并获取Future列表
                List<Future<Integer>> results = executor.invokeAll(tasks);
                
                // 合并结果
                long total = 0;
                for (Future<Integer> result : results) {
                    try {
                        total += result.get();
                    } catch (ExecutionException e) {
                        System.err.println("执行任务时出错: " + e.getCause().getMessage());
                    }
                }
                
                // 输出结果
                System.out.println("单词 '" + word + "' 在所有文件中出现的总次数: " + total);
                
            } finally {
                // 关闭线程池
                executor.shutdown();
            }
            
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * 计算指定单词在文件中出现的次数
     */
    private static Integer countWordInFile(Path path, String word) throws IOException {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path.toFile()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                // 将文本转换为小写以进行不区分大小写的搜索
                String lowerLine = line.toLowerCase();
                String lowerWord = word.toLowerCase();
                
                // 使用正则表达式匹配完整单词
                String regex = "\\b" + lowerWord + "\\b";
                java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(regex);
                java.util.regex.Matcher matcher = pattern.matcher(lowerLine);
                
                while (matcher.find()) {
                    count++;
                }
            }
        }
        
        System.out.println("文件 " + path.getFileName() + " 中单词 '" + word + "' 出现的次数: " + count);
        return count;
    }
    
    /**
     * 创建测试文件
     */
    private static void createTestFiles() throws IOException {
        // 创建测试文件1
        try (java.io.PrintWriter writer = new java.io.PrintWriter("test1.txt")) {
            writer.println("Java is a programming language.");
            writer.println("I love Java programming.");
            writer.println("Java is widely used for web development.");
        }
        
        // 创建测试文件2
        try (java.io.PrintWriter writer = new java.io.PrintWriter("test2.txt")) {
            writer.println("Learning Java is fun.");
            writer.println("Java, Java, Java! So many Java references here.");
            writer.println("The Java platform is powerful.");
        }
        
        // 创建测试文件3
        try (java.io.PrintWriter writer = new java.io.PrintWriter("test3.txt")) {
            writer.println("No mention of the target word here.");
            writer.println("Just some random text.");
            writer.println("Another line without Java.");
        }
        
        System.out.println("测试文件创建成功！");
    }
}