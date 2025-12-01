import java.util.Scanner;
import java.util.Random;

public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        System.out.print("你出什么？（石头（2）、剪刀（1）、布（0））：");
        int userChoice = scanner.nextInt();
        
        if (userChoice < 0 || userChoice > 2) {
            System.out.println("输入无效！请输入0、1或2。");
            scanner.close();
            return;
        }
        
        int computerChoice = random.nextInt(3);
        
        String userChoiceStr = getChoiceString(userChoice);
        String computerChoiceStr = getChoiceString(computerChoice);
        
        String result = determineWinner(userChoice, computerChoice);
        
        System.out.println("计算机出的是：" + computerChoiceStr + "，你出" + userChoiceStr + "，" + result);
        
        scanner.close();
    }
    
    public static String getChoiceString(int choice) {
        switch (choice) {
            case 0:
                return "布";
            case 1:
                return "剪刀";
            case 2:
                return "石头";
            default:
                return "未知";
        }
    }
    
    public static String determineWinner(int user, int computer) {
        if (user == computer) {
            return "平局。";
        }
        
        if ((user == 2 && computer == 1) || 
            (user == 1 && computer == 0) || 
            (user == 0 && computer == 2)) {
            return "你赢了。";
        } else {
            return "计算机赢了。";
        }
    }
}