import java.util.Scanner;

public class Square implements Cloneable {
    private double length;
    
    public Square(double length) {
        this.length = length;
    }
    
    public double getLength() {
        return length;
    }
    
    public void setLength(double length) {
        this.length = length;
    }
    
    @Override
    public Square clone() {
        try {
            return (Square) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Square other = (Square) obj;
        return Double.doubleToLongBits(length) == Double.doubleToLongBits(other.length);
    }
    
    @Override
    public int hashCode() {
        long temp = Double.doubleToLongBits(length);
        return (int) (temp ^ (temp >>> 32));
    }
    
    @Override
    public String toString() {
        return "Square[length=" + length + "]";
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Square类测试程序 ===");
        
        System.out.print("请输入正方形的边长：");
        double length = scanner.nextDouble();
        
        Square original = new Square(length);
        
        System.out.println("\n=== 测试toString()方法 ===");
        System.out.println("原始对象：" + original);
        
        System.out.println("\n=== 测试clone()方法 ===");
        Square cloned = original.clone();
        System.out.println("克隆对象：" + cloned);
        System.out.println("是否是同一个对象(==)：" + (original == cloned));
        
        System.out.println("\n=== 修改克隆对象的边长 ===");
        System.out.print("请输入修改后的边长：");
        double newLength = scanner.nextDouble();
        cloned.setLength(newLength);
        System.out.println("原始对象：" + original);
        System.out.println("克隆对象：" + cloned);
        
        System.out.println("\n=== 测试equals()方法 ===");
        Square sameLength = new Square(length);
        System.out.println("相同边长的新对象：" + sameLength);
        System.out.println("原始对象与克隆对象相等(equals)：" + original.equals(cloned));
        System.out.println("原始对象与相同边长对象相等(equals)：" + original.equals(sameLength));
        
        scanner.close();
    }
}