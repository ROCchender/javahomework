public class Triangle {
    private double a;
    private double b;
    private double c;
    
    public Triangle() {
        this.a = 0.0;
        this.b = 0.0;
        this.c = 0.0;
    }
    
    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    
    public double area() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    
    public double getA() {
        return a;
    }
    
    public void setA(double a) {
        this.a = a;
    }
    
    public double getB() {
        return b;
    }
    
    public void setB(double b) {
        this.b = b;
    }
    
    public double getC() {
        return c;
    }
    
    public void setC(double c) {
        this.c = c;
    }
}

class TriangleTest {
    public static void main(String[] args) {
        System.out.println("=== 测试Triangle类 ===");
        
        System.out.println("\n1. 使用默认构造方法创建三角形：");
        Triangle t1 = new Triangle();
        System.out.println("   边长：a = " + t1.getA() + ", b = " + t1.getB() + ", c = " + t1.getC());
        
        System.out.println("\n2. 使用参数构造方法创建三角形(3, 4, 5)：");
        Triangle t2 = new Triangle(3, 4, 5);
        System.out.println("   边长：a = " + t2.getA() + ", b = " + t2.getB() + ", c = " + t2.getC());
        System.out.println("   面积：" + t2.area());
        
        System.out.println("\n3. 使用setter方法修改三角形t1的边长：");
        t1.setA(10);
        t1.setB(10);
        t1.setC(10);
        System.out.println("   修改后边长：a = " + t1.getA() + ", b = " + t1.getB() + ", c = " + t1.getC());
        System.out.println("   面积：" + t1.area());
        
        System.out.println("\n4. 测试另一个三角形(6, 8, 10)：");
        Triangle t3 = new Triangle(6, 8, 10);
        System.out.println("   边长：a = " + t3.getA() + ", b = " + t3.getB() + ", c = " + t3.getC());
        System.out.println("   面积：" + t3.area());
    }
}