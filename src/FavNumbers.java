import java.util.Scanner;

public class FavNumbers {
    public static void main(String[] args) {

        Scanner pipe = new Scanner(System.in);
        int favNum = SafeInput.getInt(pipe,"Enter your favorite number");
        System.out.println("Your favorite number is: " + favNum);

        double favDouble = SafeInput.getDouble(pipe, "Enter your favorite double");
        System.out.println("Your favorite double is: " + favDouble);
        pipe.close();



    }
}
