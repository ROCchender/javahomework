import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("请输入您的体重（单位：千克）：");
        double weight = scanner.nextDouble();
        
        System.out.print("请输入您的身高（单位：米）：");
        double height = scanner.nextDouble();
        
        if (weight <= 0 || height <= 0 || height > 3) {
            System.out.println("输入的值不合理，请确保体重和身高为正数，且身高以米为单位。");
            return;
        }
        
        double bmi = weight / (height * height);
        
        System.out.printf("您的BMI指数为：%.2f\n", bmi);
        
        scanner.close();
    }
}