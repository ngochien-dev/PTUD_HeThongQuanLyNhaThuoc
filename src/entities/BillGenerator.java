package entities;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;

/**
 *
 * @author ngoch
 */
public class BillGenerator {

    public static String generateBillIdHD() {
        // Lấy ngày hiện tại
        LocalDate currentDate = LocalDate.now();

        // Định dạng ngày theo kiểu "yyyyMMdd"
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyMMdd");
        String datePart = currentDate.format(formatter);

        // Tạo chuỗi 4 ký tự ngẫu nhiên
        String randomPart = generateRandomString(4);

        // Kết hợp phần ngày tháng năm và chuỗi ngẫu nhiên
        return datePart + randomPart;
    }

    private static String generateRandomString(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder randomString = new StringBuilder();

        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            randomString.append(characters.charAt(index));
        }

        return randomString.toString();
    }

    public static String generateBillIdPN() {
        // Lấy ngày hiện tại
        LocalDate currentDate = LocalDate.now();

        // Định dạng ngày theo kiểu "yyyyMMdd"
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyMMdd");
        String datePart = currentDate.format(formatter);

        // Tạo chuỗi 4 ký tự ngẫu nhiên
        String randomPart = generateRandomString(4);

        // Kết hợp phần ngày tháng năm và chuỗi ngẫu nhiên
        return datePart + randomPart;
    }
}
