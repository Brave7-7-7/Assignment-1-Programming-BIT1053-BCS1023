import java.util.Scanner;

public class assignment1{

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double unitRate = 0.70; // RM 0.70 per kWh

        
        System.out.print("Enter your name: ");
        String name = input.nextLine();

        System.out.print("Enter your account number: ");
        String accountNumber = input.nextLine();

        double usage;
        do {
            System.out.print("Enter monthly usage (kWh): ");
            usage = input.nextDouble();

            if (usage < 0) {
                System.out.println("Usage cannot be negative! Please enter again.");
            }

        } while (usage < 0);

        
        double totalCost = usage * unitRate;
        System.out.println("\nUtility Bill Summary");
        System.out.println("Customer Name      : " + name);
        System.out.println("Account Number     : " + accountNumber);
        System.out.println("Monthly Usage (kWh): " + usage);
        System.out.println("Unit Rate (RM/kWh) : " + unitRate);
        System.out.println("Total Cost (RM)    : " + totalCost);
    }
}



