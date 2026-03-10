import java.util.Scanner;

public class CheckOut {
    public static void main(String[] args) {

        Scanner pipe = new Scanner(System.in);
        double amount = 0.0;
        boolean moreItems;

        do
        {
            double price = SafeInput.getRangedDouble(pipe,"Enter the price of the item", 0.5, 10.0);
            amount += price;
            moreItems = SafeInput.getYNConfirm(pipe,"Do you want to add another item?");

        }while(moreItems);

        System.out.printf("Your total is: $%.2f\n",amount);
        pipe.close();
    }
}
