import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class InvalidPhoneNumberLengthException extends Exception {
    public InvalidPhoneNumberLengthException(String message) {
        super(message);
    }

    public static void validatePhoneNumber(String phone) throws InvalidPhoneNumberLengthException {
        if (phone.contains(" ")) {
            throw new InvalidPhoneNumberLengthException("Khong duoc chua khoang trang");
        }

        if (phone.length() != 10) {
            throw new InvalidPhoneNumberLengthException("Do dai khong hop le (phai dung 10 so)");
        }

        for (int i = 0; i < phone.length(); i++) {
            char c = phone.charAt(i);
            if (!Character.isDigit(c)) {
                throw new InvalidPhoneNumberLengthException("Chua ky tu khong hop le");
            }
        }
    }
}

public class Gioi2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Nhap danh sach so dien thoai (ngan cach boi dau phay):");
        String input = scanner.nextLine();

        String[] rawPhones = input.split(",");

        List<String> validPhones = new ArrayList<>();
        List<String> invalidResults = new ArrayList<>();

        for (String rawPhone : rawPhones) {
            String phone = rawPhone.trim();
            try {
                InvalidPhoneNumberLengthException.validatePhoneNumber(phone);
                validPhones.add(phone);
            } catch (InvalidPhoneNumberLengthException e) {
                invalidResults.add(phone + " : " + e.getMessage());
            }
        }

        System.out.println("\nSo dien thoai hop le:");
        for (String p : validPhones) {
            System.out.println("- " + p);
        }
        System.out.println("\nSo dien thoai khong hop le:");
        for (String r : invalidResults) {
            System.out.println("- " + r);
        }
        scanner.close();
    }
}