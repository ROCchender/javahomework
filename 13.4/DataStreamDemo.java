import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Random;

public class DataStreamDemo {
    public static void main(String[] args) {
        String filePath = "data.dat";
        int count = 10;
        int min = 1000;
        int max = 2000;
        
        System.out.println("生成的随机数：");
        
        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(filePath))) {
            Random random = new Random();
            for (int i = 0; i < count; i++) {
                int num = random.nextInt(max - min + 1) + min;
                System.out.print(num + " ");
                dos.writeInt(num);
            }
            System.out.println();
            System.out.println("\n数据已成功写入文件：" + filePath);
        } catch (IOException e) {
            System.out.println("写入文件时发生错误：" + e.getMessage());
            e.printStackTrace();
        }
        
        System.out.println("\n从文件中读取的数据：");
        
        try (DataInputStream dis = new DataInputStream(new FileInputStream(filePath))) {
            int sum = 0;
            for (int i = 0; i < count; i++) {
                int num = dis.readInt();
                System.out.print(num + " ");
                sum += num;
            }
            System.out.println();
            System.out.println("\n读取的数据总和：" + sum);
            System.out.println("读取的数据平均值：" + (double)sum / count);
        } catch (IOException e) {
            System.out.println("读取文件时发生错误：" + e.getMessage());
            e.printStackTrace();
        }
    }
}