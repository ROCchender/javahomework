import java.util.Scanner;

public class ISBNValidator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("请输入ISBN-13：");
        String isbn = scanner.nextLine();
        scanner.close();
        
        if (isValidISBN13(isbn)) {
            System.out.println(isbn + " 是合法的ISBN-13。");
        } else {
            System.out.println(isbn + " 不是合法的ISBN-13。");
        }
    }
    
    public static boolean isValidISBN13(String isbn) {
        if (isbn == null || isbn.isEmpty()) {
            return false;
        }
        
        String cleanISBN = isbn.replaceAll("-", "");
        
        if (cleanISBN.length() != 13) {
            return false;
        }
        
        for (char c : cleanISBN.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        
        int sum = 0;
        for (int i = 0; i < 12; i++) {
            int digit = Character.getNumericValue(cleanISBN.charAt(i));
            sum += (i % 2 == 0) ? digit : digit * 3;
        }
        
        int checkDigit = 10 - (sum % 10);
        if (checkDigit == 10) {
            checkDigit = 0;
        }
        
        int lastDigit = Character.getNumericValue(cleanISBN.charAt(12));
        return checkDigit == lastDigit;
    }
}