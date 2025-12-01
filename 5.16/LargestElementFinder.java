import java.util.Scanner;

public class LargestElementFinder {

    public static int[] locateLargest(double[][] a) {
        if (a == null || a.length == 0 || a[0].length == 0) {
            return new int[]{-1, -1}; 
        }
        
        int maxRow = 0;
        int maxCol = 0;
        double maxValue = a[0][0];
        
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] > maxValue) {
                    maxValue = a[i][j];
                    maxRow = i;
                    maxCol = j;
                }
            }
        }
        
        return new int[]{maxRow, maxCol}; 
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("请输入数组的行数和列数：");
        int rows = scanner.nextInt();
        int cols = scanner.nextInt();

        double[][] array = new double[rows][cols];
        
        System.out.println("请输入每行元素值：");
        scanner.nextLine(); 
        
        for (int i = 0; i < rows; i++) {
            boolean validInput = false;
            while (!validInput) {
                System.out.print("第" + (i + 1) + "行：");
                String line = scanner.nextLine().trim();
                if (line.isEmpty()) {
                    System.out.println("输入不能为空，请重新输入。");
                    continue;
                }
                String[] values = line.split("\\s+"); 
                if (values.length != cols) {
                    System.out.println("输入的元素数量与列数不匹配，请重新输入" + cols + "个元素。");
                } else {
                    try {
                        for (int j = 0; j < cols; j++) {
                            array[i][j] = Double.parseDouble(values[j]);
                        }
                        validInput = true;
                    } catch (NumberFormatException e) {
                        System.out.println("输入的元素不是有效的数字，请重新输入。");
                    }
                }
            }
        }
        
        int[] position = locateLargest(array);
        
        System.out.println("最大元素的位置是(" + position[0] + "," + position[1] + ")。");
        
        scanner.close();
    }
}