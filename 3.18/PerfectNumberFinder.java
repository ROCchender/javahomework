public class PerfectNumberFinder {
    public static void main(String[] args) {
        System.out.println("1到1000之间的完全数有：");
        
        for (int i = 1; i <= 1000; i++) {
            if (isPerfectNumber(i)) {
                System.out.println(i);
                printFactors(i);
            }
        }
    }
    
    public static boolean isPerfectNumber(int number) {
        int sum = 0;
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }
        return sum == number;
    }
    
    public static void printFactors(int number) {
        System.out.print("  因子分解：" + number + " = 1");
        int sum = 1;
        for (int i = 2; i < number; i++) {
            if (number % i == 0) {
                sum += i;
                System.out.print(" + " + i);
            }
        }
        System.out.println();
    }
}