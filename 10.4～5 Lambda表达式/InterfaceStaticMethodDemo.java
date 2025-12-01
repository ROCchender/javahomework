import java.util.Arrays;

interface ParentInterface {
    static void staticMethod() {
        System.out.println("这是ParentInterface的静态方法");
    }
    
    default void defaultMethod() {
        System.out.println("这是ParentInterface的默认方法");
    }
    
    void abstractMethod();
}

interface ChildInterface extends ParentInterface {

    @Override
    default void defaultMethod() {
        System.out.println("这是ChildInterface重写的默认方法");
    }
}

class ImplementationClass implements ChildInterface {
    @Override
    public void abstractMethod() {
        System.out.println("ImplementationClass实现了抽象方法");
    }

}

class AnotherImplementation implements ParentInterface {
    @Override
    public void abstractMethod() {
        System.out.println("AnotherImplementation实现了抽象方法");
    }

}

public class InterfaceStaticMethodDemo {
    public static void main(String[] args) {
        System.out.println("=== 10.4 接口静态方法继承特性演示 ===");
        System.out.println("\n1. 测试父接口的静态方法：");

        ParentInterface.staticMethod();
        
        System.out.println("\n2. 测试子接口是否能继承静态方法：");

        System.out.println("❌ 子接口不能继承父接口的静态方法");
        System.out.println("   说明：ChildInterface.staticMethod() 会导致编译错误");
        
        System.out.println("\n3. 测试实现类是否能继承静态方法：");
        ImplementationClass impl = new ImplementationClass();

        System.out.println("❌ 实现类不能继承接口的静态方法");
        System.out.println("   说明：impl.staticMethod() 会导致编译错误");
        
        System.out.println("\n4. 测试默认方法的继承：");
        impl.defaultMethod(); 
        
        System.out.println("\n5. 测试直接实现父接口的类：");
        AnotherImplementation another = new AnotherImplementation();
        another.defaultMethod(); 
        
        System.out.println("\n6. 结论：");
        System.out.println("✅ 接口的静态方法只能通过接口名直接调用");
        System.out.println("✅ 子接口不能继承父接口的静态方法");
        System.out.println("✅ 实现类不能继承接口的静态方法");
        System.out.println("✅ 默认方法可以被子接口重写和被实现类继承");
    }
}