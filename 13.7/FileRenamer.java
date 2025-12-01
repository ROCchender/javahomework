import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.io.IOException;
import java.util.Scanner;

public class FileRenamer {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("文件重命名程序");
        System.out.println("=============");
        
        System.out.print("请输入源文件路径: ");
        String sourcePath = scanner.nextLine();
        
        System.out.print("请输入目标文件路径: ");
        String targetPath = scanner.nextLine();
        
        Path source = Paths.get(sourcePath);
        Path target = Paths.get(targetPath);
        
        if (!Files.exists(source)) {
            System.out.println("错误: 源文件不存在!");
            return;
        }
        
        if (Files.exists(target)) {
            System.out.println("错误: 目标文件已存在!");
            return;
        }
        
        try {
            Files.move(source, target, StandardCopyOption.ATOMIC_MOVE);
            System.out.println("文件重命名成功!");
            System.out.println("源文件: " + sourcePath);
            System.out.println("目标文件: " + targetPath);
        } catch (IOException e) {
            System.out.println("文件重命名失败: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}