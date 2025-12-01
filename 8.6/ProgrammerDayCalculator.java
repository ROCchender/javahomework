import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class ProgrammerDayCalculator {
    public static void main(String[] args) {
        int year = 2017;
        int programmerDayOfYear = 256;
        
        LocalDate startOfYear = LocalDate.of(year, 1, 1);
        LocalDate programmerDay = startOfYear.plusDays(programmerDayOfYear - 1);
        
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy年MM月dd日");
        
        System.out.println("=== 程序员日计算程序 ===");
        System.out.println(year + "年的第" + programmerDayOfYear + "天是程序员日");
        System.out.println(year + "年的程序员日是：" + programmerDay.format(formatter));
        System.out.println("ISO格式：" + programmerDay);
        System.out.println("月份：" + programmerDay.getMonthValue() + "月");
        System.out.println("日期：" + programmerDay.getDayOfMonth() + "日");
        System.out.println("星期：" + getDayOfWeek(programmerDay.getDayOfWeek().getValue()));
    }
    
    private static String getDayOfWeek(int dayOfWeekValue) {
        String[] weekdays = {"", "星期一", "星期二", "星期三", "星期四", "星期五", "星期六", "星期日"};
        return weekdays[dayOfWeekValue];
    }
}