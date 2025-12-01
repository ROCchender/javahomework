import java.lang.annotation.*;

/**
 * 自定义注解演示程序
 * 将Author注解定义和使用示例整合在一个文件中
 */
@AuthorAnnotationDemo.Author(
    firstName="ZEGANG",
    lastName="SHEN",
    internalEmployee=true
)
public class AuthorAnnotationDemo {
    
    /**
     * Author注解定义
     * 用于标记类的作者信息
     */
    @Retention(RetentionPolicy.RUNTIME)
    @Target(ElementType.TYPE)
    @Documented
    public static @interface Author {
        String firstName();
        String lastName();
        boolean internalEmployee() default false;
    }
    
    /**
     * Employee内部类，使用@Author注解
     */
    @Author(
        firstName="ZEGANG",
        lastName="SHEN",
        internalEmployee=true
    )
    public static class Employee {
        private String name;
        private int id;
        private double salary;
        
        public Employee() {
        }
        
        public Employee(String name, int id, double salary) {
            this.name = name;
            this.id = id;
            this.salary = salary;
        }
        
        public String getName() {
            return name;
        }
        
        public void setName(String name) {
            this.name = name;
        }
        
        public int getId() {
            return id;
        }
        
        public void setId(int id) {
            this.id = id;
        }
        
        public double getSalary() {
            return salary;
        }
        
        public void setSalary(double salary) {
            this.salary = salary;
        }
        
        @Override
        public String toString() {
            return "Employee{" +
                    "name='" + name + '\'' +
                    ", id=" + id +
                    ", salary=" + salary +
                    '}';
        }
    }
    
    public static void main(String[] args) {
        System.out.println("=== 自定义注解 @Author 演示程序 ===");
        
        // 1. 演示获取AuthorAnnotationDemo类的注解信息
        System.out.println("\n1. AuthorAnnotationDemo类的作者信息：");
        Class<AuthorAnnotationDemo> demoClass = AuthorAnnotationDemo.class;
        if (demoClass.isAnnotationPresent(Author.class)) {
            Author author = demoClass.getAnnotation(Author.class);
            
            System.out.println("作者信息：");
            System.out.println("- 名字：" + author.firstName());
            System.out.println("- 姓氏：" + author.lastName());
            System.out.println("- 内部员工：" + author.internalEmployee());
        }
        
        // 2. 演示获取Employee内部类的注解信息
        System.out.println("\n2. Employee内部类的作者信息：");
        Class<Employee> employeeClass = Employee.class;
        if (employeeClass.isAnnotationPresent(Author.class)) {
            Author author = employeeClass.getAnnotation(Author.class);
            
            System.out.println("作者信息：");
            System.out.println("- 名字：" + author.firstName());
            System.out.println("- 姓氏：" + author.lastName());
            System.out.println("- 内部员工：" + author.internalEmployee());
        }
        
        // 3. 演示Employee对象的创建和使用
        System.out.println("\n3. Employee对象示例：");
        Employee emp = new Employee("张三", 1001, 5000.0);
        System.out.println("Employee对象：" + emp);
        
        // 4. 显示注解定义信息
        System.out.println("\n4. 注解定义信息：");
        System.out.println("- 注解名称：@Author");
        System.out.println("- 适用目标：类、接口、枚举");
        System.out.println("- 保留策略：运行时（可通过反射获取）");
        System.out.println("- 包含属性：");
        System.out.println("  * firstName: String（作者名字）");
        System.out.println("  * lastName: String（作者姓氏）");
        System.out.println("  * internalEmployee: boolean（是否为内部员工，默认false）");
    }
}