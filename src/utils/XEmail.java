package utils;

import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import java.util.Properties;
import javax.swing.JOptionPane;

/**
 *
 * @author lexua
 */
public class XEmail {

    // Phương thức gửi email với nội dung OTP
    public void sendEmail(String emailToAddress, String otpCode) {
        try {
            // Cấu hình các thuộc tính của email
            Properties p = new Properties();
            p.put("mail.smtp.auth", "true");
            p.put("mail.smtp.starttls.enable", "true");
            p.put("mail.smtp.host", "smtp.gmail.com");
            p.put("mail.smtp.port", "587"); // Cổng 587 cho TLS
            p.put("mail.smtp.ssl.trust", "smtp.gmail.com");

            // Lấy tài khoản và mật khẩu email từ biến môi trường
            final String user = System.getenv("EMAIL_USER");
            final String pas = System.getenv("EMAIL_PASS");
//            final String user = "lexuansang14042004@gmail.com";
//            final String pas = "glbucxarwfqgicsw";

            if (user == null || pas == null) {
                JOptionPane.showMessageDialog(null, "Tài khoản hoặc mật khẩu email chưa được cấu hình.");
                return;
            }

            // Tạo phiên làm việc (session)
            Session s = Session.getInstance(p, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(user, pas);
                }
            });

            // Tạo nội dung email
            Message msg = new MimeMessage(s);
            msg.setFrom(new InternetAddress(user)); // Người gửi
            msg.setRecipients(Message.RecipientType.TO, InternetAddress.parse(emailToAddress)); // Người nhận
            msg.setSubject("Mã Xác Thực OTP"); // Tiêu đề email
            msg.setContent(
                    "<h1>Mã OTP của bạn trên phần mềm Techno là:</h1>"
                    + "<p style='font-size:18px; color:blue;'>" + otpCode + "</p>"
                    + "<p>Vui lòng nhập mã này để hoàn tất xác thực.</p>",
                    "text/html; charset=utf-8"
            );

            // Gửi email
            Transport.send(msg);
            JOptionPane.showMessageDialog(null, "Mã OTP đã được gửi tới email: " + emailToAddress);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Không thể gửi email. Chi tiết lỗi: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
