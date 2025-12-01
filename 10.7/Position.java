import java.util.Scanner;
public class Position implements Comparable<Position> {
    private double x;
    private double y;
    
    public Position() {
        this(0, 0);
    }
    
    public Position(double x, double y) {
        this.x = x;
        this.y = y;
    }
    
    public double getX() {
        return x;
    }
    
    public void setX(double x) {
        this.x = x;
    }
    
    public double getY() {
        return y;
    }
    
    public void setY(double y) {
        this.y = y;
    }
    
    public double getDistanceFromOrigin() {
        return Math.sqrt(x * x + y * y);
    }
    
    @Override
    public int compareTo(Position other) {
        double thisDistance = this.getDistanceFromOrigin();
        double otherDistance = other.getDistanceFromOrigin();
        
        if (thisDistance < otherDistance) {
            return -1;
        } else if (thisDistance > otherDistance) {
            return 1;
        } else {
            return 0;
        }
    }
    
    @Override
    public String toString() {
        return "Position(x=" + x + ", y=" + y + ", distanceFromOrigin=" + getDistanceFromOrigin() + ")";
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== Position类测试程序 ===");
        
        System.out.print("请输入第一个点的x坐标：");
        double x1 = scanner.nextDouble();
        System.out.print("请输入第一个点的y坐标：");
        double y1 = scanner.nextDouble();
        Position p1 = new Position(x1, y1);
        
        System.out.print("请输入第二个点的x坐标：");
        double x2 = scanner.nextDouble();
        System.out.print("请输入第二个点的y坐标：");
        double y2 = scanner.nextDouble();
        Position p2 = new Position(x2, y2);
        
        System.out.println("\n=== 位置信息 ===");
        System.out.println("第一个点：" + p1);
        System.out.println("第二个点：" + p2);
        
        int comparisonResult = p1.compareTo(p2);
        System.out.println("\n=== 比较结果 ===");
        if (comparisonResult < 0) {
            System.out.println("第一个点比第二个点更接近原点");
        } else if (comparisonResult > 0) {
            System.out.println("第一个点比第二个点更远离原点");
        } else {
            System.out.println("两个点到原点的距离相等");
        }
        
        scanner.close();
    }
}