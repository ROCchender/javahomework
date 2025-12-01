import java.util.*;

class Employee implements Comparable<Employee> {
    private String name;
    private int id;
    private int age; 
    private double salary;
    
    public Employee() {

    }
    
    public Employee(String name, int id, int age, double salary) {
        this.name = name;
        this.id = id;
        this.age = age;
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
    
    public int getAge() {
        return age;
    }
    
    public void setAge(int age) {
        this.age = age;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public void setSalary(double salary) {
        this.salary = salary;
    }
    
    @Override
    public int compareTo(Employee other) {

        return Integer.compare(other.age, this.age);
    }
    
    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", id=" + id +
                ", age=" + age +
                ", salary=" + salary +
                '}';
    }
}

public class EmployeeAgeComparatorDemo {
    public static void main(String[] args) {
        System.out.println("=== 10.5 Employee类按年龄比较演示 ===");

        Employee[] employees = {
            new Employee("张三", 1001, 25, 5000.0),
            new Employee("李四", 1002, 35, 8000.0),
            new Employee("王五", 1003, 28, 6000.0),
            new Employee("赵六", 1004, 40, 10000.0),
            new Employee("钱七", 1005, 30, 7000.0)
        };
        
        System.out.println("\n1. 排序前的员工列表：");
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        Arrays.sort(employees);
        
        System.out.println("\n2. 按年龄降序排序后的员工列表：");
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        List<Employee> employeeList = new ArrayList<>(Arrays.asList(employees));
        Collections.sort(employeeList);
        
        System.out.println("\n3. 使用Collections.sort()按年龄降序排序：");
        for (Employee emp : employeeList) {
            System.out.println(emp);
        }

        System.out.println("\n4. 使用Lambda表达式按年龄降序排序：");
        Arrays.sort(employees, (e1, e2) -> Integer.compare(e2.getAge(), e1.getAge()));
        for (Employee emp : employees) {
            System.out.println(emp);
        }

        System.out.println("\n5. 使用Lambda表达式按年龄升序排序：");
        Arrays.sort(employees, (e1, e2) -> Integer.compare(e1.getAge(), e2.getAge()));
        for (Employee emp : employees) {
            System.out.println(emp);
        }
        
        System.out.println("\n6. 结论：");
        System.out.println("✅ Employee类已实现Comparable接口，按年龄降序排列");
        System.out.println("✅ 年龄大的员工排在前面");
        System.out.println("✅ 支持Arrays.sort()和Collections.sort()排序");
        System.out.println("✅ 支持Lambda表达式自定义排序");
    }
}