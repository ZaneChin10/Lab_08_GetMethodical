import java.util.Scanner;

public class BirthDateTime {
    public static void main(String[] args) {

        Scanner pipe = new Scanner(System.in);
        int birthYear = SafeInput.getRangedInt(pipe,"Enter your birth year",1950,2015);
        System.out.println("Your birth year is: " + birthYear);

        int birthMonth = SafeInput.getRangedInt(pipe,"Enter your birth month",1,12);
        System.out.println("Your birth month is: " + birthMonth);

        int birthDay;
        switch (birthMonth) {
            case 1, 3, 5, 7, 8, 10, 12:
                birthDay = SafeInput.getRangedInt(pipe,"Enter your birth day",1,31);
                System.out.println("Your birth day is: " + birthDay);
                break;
            case 4, 6, 9, 11:
                birthDay = SafeInput.getRangedInt(pipe,"Enter your birth day",1,30);
                System.out.println("Your birth day is: " + birthDay);
                break;
            case 2:
                birthDay = SafeInput.getRangedInt(pipe,"Enter your birth day",1,28);
                System.out.println("Your birth day is: " + birthDay);
                break;
        }

        int birthHour = SafeInput.getRangedInt(pipe,"Enter your birth hour",1,24);
        System.out.println("Your birth hour is: " + birthHour);

        int birthMinute = SafeInput.getRangedInt(pipe,"Enter your birth minute",1,59);
        System.out.println("Your birth minute is: " + birthMinute);
        pipe.close();
    }
}
