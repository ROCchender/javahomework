import java.io.IOException;

public class ExceptionPropagationDemo_fixed {
    
    public static void methodA() throws IOException {
        System.out.println("methodA()方法被调用，声明抛出IOException");
        throw new IOException("这是一个模拟的IOException异常");
    }
    
    // 方式1：在methodB1()中捕获异常
    public static void methodB1() {
        System.out.println("methodB1()方法被调用，调用methodA()并捕获异常");
        try {
            methodA(); 
        } catch (IOException e) {
            System.out.println("在methodB1()中捕获到异常：" + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // 方式2：在methodB2()中声明抛出异常
    public static void methodB2() throws IOException {
        System.out.println("methodB2()方法被调用，调用methodA()并声明抛出异常");
        methodA(); 
    }
    
    public static void main(String[] args) {
        System.out.println("=== 12.5 异常传播演示程序 ===");
        
        System.out.println("\n1. 测试方式1：在methodB1()中捕获异常");
        System.out.println("main()方法调用methodB1()");
        methodB1(); 
        System.out.println("方式1测试完成，程序继续执行\n");
        
        System.out.println("2. 测试方式2：在methodB2()中声明抛出异常");
        System.out.println("main()方法调用methodB2()");
        try {
            methodB2(); 
        } catch (IOException e) {
            System.out.println("在main()方法中捕获到从methodB2()传播上来的异常：" + e.getMessage());
            e.printStackTrace();
        }
        System.out.println("方式2测试完成，程序继续执行");
        
        System.out.println("\n程序执行结束");
    }
}