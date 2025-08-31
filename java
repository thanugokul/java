import java.util.Scanner;

public class SIPCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Take user input
        System.out.print("Enter Monthly Investment (₹): ");
        double monthlyInvestment = sc.nextDouble();

        System.out.print("Enter Expected Annual Return Rate (%): ");
        double annualRate = sc.nextDouble();

        System.out.print("Enter Time Period (in years): ");
        int years = sc.nextInt();

        // Step 2: Convert annual rate to monthly rate
        double monthlyRate = (annualRate / 100) / 12;

        // Step 3: Number of months
        int months = years * 12;

        // Step 4: SIP formula
        // Future Value = P * [ ( (1 + r)^n - 1 ) * (1 + r) / r ]
        double futureValue = monthlyInvestment * 
                ((Math.pow(1 + monthlyRate, months) - 1) * (1 + monthlyRate) / monthlyRate);

        // Step 5: Display results
        double investedAmount = monthlyInvestment * months;
        double profit = futureValue - investedAmount;

        System.out.println("\n--- SIP Calculation Result ---");
        System.out.println("Total Invested Amount: ₹" + investedAmount);
        System.out.println("Future Value (Maturity Amount): ₹" + String.format("%.2f", futureValue));
        System.out.println("Profit (Wealth Gain): ₹" + String.format("%.2f", profit));

        sc.close();
    }
}
