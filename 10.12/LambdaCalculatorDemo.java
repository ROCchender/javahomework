@FunctionalInterface
interface Calculator {
    public abstract double calculate(int a, int b);
    
    public default int subtract(int a, int b) {
        return a - b;
    }
    
    public default int add(int a, int b) {
        return a + b;
    }
}

public class LambdaCalculatorDemo {
    public static void main(String[] args) {
        System.out.println("=== 10.12 Lambda表达式实现Calculator接口 ===");
        
        Calculator calculator = (a, b) -> {
            int squareA = a * a;
            int squareB = b * b;
            return squareA + squareB;
        };
        
        System.out.println("\n1. 计算 3² + 4²：");
        System.out.println("结果：" + calculator.calculate(3, 4));
        
        System.out.println("\n2. 计算 5² + 12²：");
        System.out.println("结果：" + calculator.calculate(5, 12));
        
        System.out.println("\n3. 计算 7² + 24²：");
        System.out.println("结果：" + calculator.calculate(7, 24));
        
        System.out.println("\n4. 使用默认方法（加法）：");
        System.out.println("3 + 4 = " + calculator.add(3, 4));
        
        System.out.println("\n5. 使用默认方法（减法）：");
        System.out.println("10 - 6 = " + calculator.subtract(10, 6));
        
        Calculator simplified = (a, b) -> a * a + b * b;
        
        System.out.println("\n6. 简化Lambda表达式：");
        System.out.println("2² + 2² = " + simplified.calculate(2, 2));
    }
}