public class Point<T> {
    private T x;
    private T y;

    public Point(T x, T y) {
        this.x = x;
        this.y = y;
    }

    public T getX() {
        return x;
    }

    public void setX(T x) {
        this.x = x;
    }

    public T getY() {
        return y;
    }

    public void setY(T y) {
        this.y = y;
    }

    public void translate(T deltaX, T deltaY) {

        if (x instanceof Integer && deltaX instanceof Integer) {
            this.x = (T)(Integer)((Integer)x + (Integer)deltaX);
            this.y = (T)(Integer)((Integer)y + (Integer)deltaY);
        } else if (x instanceof Double && deltaX instanceof Double) {
            this.x = (T)(Double)((Double)x + (Double)deltaX);
            this.y = (T)(Double)((Double)y + (Double)deltaY);
        } else {

            this.x = deltaX;
            this.y = deltaY;
        }
    }
    
    @Override
    public String toString() {
        return "Point{" +
                "x=" + x +
                ", y=" + y +
                "}";
    }
    
    public static void main(String[] args) {
        System.out.println("=== 11.1 泛型类 Point<T> 测试 ===");

        System.out.println("\n1. 创建 Point<Integer> 对象：");
        Point<Integer> intPoint = new Point<>(10, 20);
        System.out.println("初始坐标：" + intPoint);

        intPoint.setX(15);
        intPoint.setY(25);
        System.out.println("使用setter修改后：" + intPoint);

        System.out.println("使用getter获取坐标：x = " + intPoint.getX() + ", y = " + intPoint.getY());

        intPoint.translate(5, 5);
        System.out.println("translate(5, 5)后：" + intPoint);

        System.out.println("\n2. 创建 Point<Double> 对象：");
        Point<Double> doublePoint = new Point<>(3.5, 7.8);
        System.out.println("初始坐标：" + doublePoint);

        doublePoint.setX(4.2);
        doublePoint.setY(8.6);
        System.out.println("使用setter修改后：" + doublePoint);

        System.out.println("使用getter获取坐标：x = " + doublePoint.getX() + ", y = " + doublePoint.getY());

        doublePoint.translate(1.5, 2.2);
        System.out.println("translate(1.5, 2.2)后：" + doublePoint);
    }
}