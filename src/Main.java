import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Yêu cầu người dùng nhập độ dài n
        System.out.print("Nhập độ dài chuỗi n (1 <= n <= 1000): ");
        int n = scanner.nextInt();

        // Kiểm tra điều kiện đầu vào
        if (n < 1 || n > 1000) {
            System.out.println("Vui lòng nhập n trong khoảng từ 1 đến 1000.");
        } else {
            // Gọi hàm tạo chuỗi ngẫu nhiên và in kết quả
            String randomString = generateRandomString(n);
            System.out.println("Chuỗi ngẫu nhiên: " + randomString);
        }

        scanner.close();
    }

    /**
     * Hàm tạo chuỗi ngẫu nhiên gồm chữ cái và số
     */
    public static String generateRandomString(int length) {
        // Tập hợp các kí tự cho phép
        String allowedChars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

        // Khởi tạo StringBuilder với dung lượng định trước để tối ưu hiệu suất
        StringBuilder sb = new StringBuilder(length);
        Random random = new Random();

        // Vòng lặp n lần để chọn ngẫu nhiên n kí tự
        for (int i = 0; i < length; i++) {
            // Lấy ngẫu nhiên một vị trí index trong chuỗi allowedChars
            int randomIndex = random.nextInt(allowedChars.length());

            // Lấy kí tự tại vị trí randomIndex và thêm vào StringBuilder
            char randomChar = allowedChars.charAt(randomIndex);
            sb.append(randomChar);
        }

        // Chuyển StringBuilder thành String và trả về
        return sb.toString();
    }
}