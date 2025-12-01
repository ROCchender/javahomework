import java.util.Scanner;

public class LoanCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("请输入贷款的年利率（不带%符号，例如：5.25表示5.25%）：");
        double annualInterestRate = scanner.nextDouble();
        
        System.out.print("请输入贷款总金额（单位：元）：");
        double loanAmount = scanner.nextDouble();
        
        System.out.print("请输入贷款年数：");
        int years = scanner.nextInt();
        
        double monthlyInterestRate = annualInterestRate / 100 / 12;
        int totalMonths = years * 12;
        
        double monthlyPayment = (loanAmount * monthlyInterestRate) / 
                              (1 - 1 / Math.pow(1 + monthlyInterestRate, totalMonths));
        
        double totalPayment = monthlyPayment * totalMonths;
        
        System.out.printf("月支付金额：%.2f元\n", monthlyPayment);
        System.out.printf("总偿还金额：%.2f元\n", totalPayment);
        
        scanner.close();
    }
}