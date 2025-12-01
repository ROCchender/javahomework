import java.util.Scanner;

interface Shape {
    double getArea();
    double getPerimeter();
}

class Circle implements Shape {
    private double radius;
    
    public Circle() {
        this.radius = 0.0;
    }
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    public double getRadius() {
        return radius;
    }
    
    public void setRadius(double radius) {
        this.radius = radius;
    }
    
    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }
    
    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}

class Triangle implements Shape {
    private double a;
    private double b;
    private double c;
    
    public Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    
    @Override
    public double getArea() {
        double s = (a + b + c) / 2;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }
    
    @Override
    public double getPerimeter() {
        return a + b + c;
    }
}

class Rectangle implements Shape {
    private double width;
    private double height;
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }
    
    @Override
    public double getArea() {
        return width * height;
    }
    
    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}

class Cylinder {
    private Shape base;
    private double height;
    
    public Cylinder() {
        this.base = new Circle();
        this.height = 0.0;
    }
    
    public Cylinder(Shape base, double height) {
        this.base = base;
        this.height = height;
    }
    
    public Shape getBase() {
        return base;
    }
    
    public void setBase(Shape base) {
        this.base = base;
    }
    
    public double getHeight() {
        return height;
    }
    
    public void setHeight(double height) {
        this.height = height;
    }
    
    public double getArea() {
        return 2 * base.getArea() + base.getPerimeter() * height;
    }
    
    public double getVolume() {
        return base.getArea() * height;
    }
}

public class CylinderDemo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== 圆柱体计算器 ===");
        System.out.println("请选择底面图形类型：");
        System.out.println("1. 圆形");
        System.out.println("2. 三角形");
        System.out.println("3. 长方形");
        
        int choice = scanner.nextInt();
        Shape base = null;
        
        switch (choice) {
            case 1:
                System.out.print("请输入圆的半径：");
                double radius = scanner.nextDouble();
                base = new Circle(radius);
                break;
            case 2:
                System.out.print("请输入三角形的三条边长（用空格分隔）：");
                double a = scanner.nextDouble();
                double b = scanner.nextDouble();
                double c = scanner.nextDouble();
                base = new Triangle(a, b, c);
                break;
            case 3:
                System.out.print("请输入长方形的长和宽（用空格分隔）：");
                double width = scanner.nextDouble();
                double rectHeight = scanner.nextDouble();
                base = new Rectangle(width, rectHeight);
                break;
            default:
                System.out.println("无效的选择，默认使用圆形。");
                base = new Circle();
        }
        
        System.out.print("请输入圆柱体的高度：");
        double height = scanner.nextDouble();
        
        Cylinder cylinder = new Cylinder(base, height);
        
        System.out.println("\n=== 计算结果 ===");
        System.out.printf("底面面积：%.2f\n", base.getArea());
        System.out.printf("圆柱体表面积：%.2f\n", cylinder.getArea());
        System.out.printf("圆柱体体积：%.2f\n", cylinder.getVolume());
        
        scanner.close();
    }
}