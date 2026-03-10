import java.util.Scanner;

public class GetUserName {
    public static void main(String[] args) {

        Scanner pipe = new Scanner(System.in);
        String name = SafeInput.getNonZeroLenString(pipe,"Enter your name");
        System.out.println("Your name is: " + name);
        pipe.close();
    }
}
