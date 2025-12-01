import java.time.LocalDate;

public class CurrentDate {
    public static void main(String[] args) {
        LocalDate today = LocalDate.now();
        System.out.println("当前日期：" + today);
    }
}