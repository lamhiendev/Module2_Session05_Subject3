import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HW3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        Pattern pat = Pattern.compile("^(?=.*[A-Z])(?=.*[a-z])(?=.*[0-9])(?=.*[@#$!%])[A-Za-z0-9@#$!%]{8,}$");
        Matcher mat = pat.matcher(str);
        if(mat.find()) {
            System.out.println("Mật khẩu hợp lệ");
        }else System.out.println("Mật khẩu không hợp lệ");
    }
}
