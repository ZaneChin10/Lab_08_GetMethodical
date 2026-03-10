import java.util.Scanner;

public class Reggie {
    public static void main(String[] args) {

        Scanner pipe = new Scanner(System.in);

        String SSN_regEx = "^\\d{3}-\\d{2}-\\d{4}$";
        String UC_ID_regEx = "^(M|m)\\d{5}$";
        String menuChoiceRegEx = "^[OoSsVvQq]$";

        String SSN = SafeInput.getRegExString(pipe,"Enter your SSN", SSN_regEx);
        System.out.println("Your SSN is: " + SSN);

        String UCID = SafeInput.getRegExString(pipe, "Enter your UCID", UC_ID_regEx);
        System.out.println("Your UCID is: " + UCID);

        String menuChoice = SafeInput.getRegExString(pipe, "Enter your menu choice", menuChoiceRegEx);
        System.out.println("Your menu choice is: " + menuChoice);
        pipe.close();
    }
}
