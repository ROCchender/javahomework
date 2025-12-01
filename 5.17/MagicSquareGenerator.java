import java.util.Scanner;

public class MagicSquareGenerator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n;

        do {
            System.out.print("请输入魔方矩阵的大小（1~99）：");
            while (!scanner.hasNextInt()) {
                System.out.println("输入无效，请输入一个整数。");
                scanner.next();
                System.out.print("请输入魔方矩阵的大小（1~99）：");
            }
            n = scanner.nextInt();
            
            if (n < 1 || n > 99) {
                System.out.println("输入超出范围，请输入1~99之间的整数。");
            } else if (n % 2 == 0) {
                System.out.println("请输入奇数。");
            }
        } while (n < 1 || n > 99 || n % 2 == 0);

        int[][] magicSquare = generateMagicSquare(n);

        printMagicSquare(magicSquare);
        
        scanner.close();
    }

    public static int[][] generateMagicSquare(int n) {
        int[][] magicSquare = new int[n][n];
        int row = 0; 
        int col = n / 2; 

        for (int num = 1; num <= n * n; num++) {
            magicSquare[row][col] = num;

            int nextRow = (row - 1 + n) % n; 
            int nextCol = (col + 1) % n; 

            if (magicSquare[nextRow][nextCol] != 0) {
                nextRow = (row + 1) % n;
                nextCol = col;
            }
            
            row = nextRow;
            col = nextCol;
        }
        
        return magicSquare;
    }
    
    public static void printMagicSquare(int[][] magicSquare) {
        for (int[] row : magicSquare) {
            for (int num : row) {
                System.out.printf("%6d", num);
            }
            System.out.println();
        }
    }
}