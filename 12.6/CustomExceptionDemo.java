import java.io.IOException;

/**
 * 12.6 自定义异常演示程序
 * 将MyException自定义异常类和使用示例整合在一个文件中
 */
public class CustomExceptionDemo {
    
    /**
     * 自定义异常类
     * 继承Exception类，演示自定义异常的创建和使用
     */
    public static class MyException extends Exception {
        
        // 构造方法，接收String类型参数
        public MyException(String message) {
            super(message); // 调用父类构造方法保存异常信息
        }
        
        // 打印保存下来的String对象的方法
        public void printErrorMessage() {
            System.out.println("自定义异常消息: " + getMessage());
        }
    }
    
    // 一个可能抛出MyException异常的方法
    public static void checkValue(int value) throws MyException {
        if (value < 0) {
            // 创建MyException对象并抛出
            throw new MyException("输入值不能为负数！当前值: " + value);
        }
        System.out.println("值检查通过: " + value);
    }
    
    public static void main(String[] args) {
        System.out.println("=== 12.6 自定义异常演示程序 ===");
        
        // 测试用例1：正常情况（不抛出异常）
        System.out.println("\n1. 测试正常情况：");
        try {
            checkValue(10); // 不会抛出异常
        } catch (MyException e) {
            System.out.println("捕获到异常: " + e.getMessage());
            e.printErrorMessage();
        }
        
        // 测试用例2：异常情况（抛出并捕获MyException）
        System.out.println("\n2. 测试异常情况：");
        try {
            checkValue(-5); // 会抛出MyException异常
        } catch (MyException e) {
            System.out.println("在catch块中捕获到异常并打印传递的String消息：");
            System.out.println("1. 使用getMessage()方法: " + e.getMessage());
            System.out.println("2. 使用自定义的printErrorMessage()方法:");
            e.printErrorMessage();
            System.out.println("3. 打印异常堆栈信息:");
            e.printStackTrace();
        }
        
        // 测试用例3：直接创建并抛出MyException对象（不通过方法）
        System.out.println("\n3. 直接创建并抛出MyException对象：");
        try {
            // 直接在main方法中创建MyException对象并抛出
            throw new MyException("这是直接从main方法抛出的自定义异常");
        } catch (MyException e) {
            System.out.println("捕获到直接抛出的异常：");
            e.printErrorMessage();
        }
        
        System.out.println("\n程序执行结束，所有异常都被正确处理");
    }
}