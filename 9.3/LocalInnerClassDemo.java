public class LocalInnerClassDemo {
    private int outerInstanceVar = 100;
    private static int outerStaticVar = 200;
    
    public void demonstrateLocalInnerClass() {
        final int methodLocalVar = 300;
        final String methodParam = "Hello";
        
        class LocalInnerClass {
            private int innerVar = 400;
            
            public void accessMembers() {
                System.out.println("=== 局部内部类访问权限测试 ===");
                System.out.println("1. 访问外层类实例变量: outerInstanceVar = " + outerInstanceVar);
                System.out.println("2. 访问外层类静态变量: outerStaticVar = " + outerStaticVar);
                System.out.println("3. 访问方法参数(需final): methodParam = " + methodParam);
                System.out.println("4. 访问方法局部变量(需final): methodLocalVar = " + methodLocalVar);
                System.out.println("5. 访问内部类自己的变量: innerVar = " + innerVar);
            }
            
            public void modifyOuterMembers() {
                outerInstanceVar = 150;
                outerStaticVar = 250;
                innerVar = 450;
                System.out.println("\n=== 修改变量测试 ===");
                System.out.println("修改后的外层类实例变量: outerInstanceVar = " + outerInstanceVar);
                System.out.println("修改后的外层类静态变量: outerStaticVar = " + outerStaticVar);
                System.out.println("修改后的内部类变量: innerVar = " + innerVar);
            }
        }
        
        LocalInnerClass inner = new LocalInnerClass();
        inner.accessMembers();
        inner.modifyOuterMembers();
        
        demonstrateEffectivelyFinal();
    }
    
    public void demonstrateEffectivelyFinal() {
        System.out.println("\n=== effectively final 测试 ===");
        
        int effectivelyFinalVar = 500;
        String notFinalVar = "Initial";
        
        class AnotherLocalInnerClass {
            public void accessVariables() {
                System.out.println("访问 effectively final 变量: " + effectivelyFinalVar);
                System.out.println("访问外层类实例变量: " + outerInstanceVar);
            }
        }
        
        AnotherLocalInnerClass inner = new AnotherLocalInnerClass();
        inner.accessVariables();
    }
    
    public static void demonstrateStaticContext() {
        final int staticMethodVar = 600;
        
        class StaticLocalInnerClass {
            public void accessStaticContext() {
                System.out.println("\n=== 静态上下文中的局部内部类 ===");
                System.out.println("访问外层类静态变量: " + outerStaticVar);
                System.out.println("访问静态方法的局部变量: " + staticMethodVar);
            }
        }
        
        StaticLocalInnerClass inner = new StaticLocalInnerClass();
        inner.accessStaticContext();
    }
    
    public static void main(String[] args) {
        System.out.println("=== 局部内部类演示程序 ===");
        
        LocalInnerClassDemo demo = new LocalInnerClassDemo();
        demo.demonstrateLocalInnerClass();
        
        demonstrateStaticContext();
        
        System.out.println("\n=== 测试完成 ===");
        System.out.println("结论：");
        System.out.println("1. 局部内部类可以直接访问外层类的所有成员");
        System.out.println("2. 局部内部类访问方法参数和局部变量时，这些变量必须是final或effectively final");
    }
}