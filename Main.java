import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BankAccountDAO dao = new BankAccountDAO();

        while (true) {

            System.out.println("\n===== BANKING SYSTEM =====");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit");
            System.out.println("5. Withdraw");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                case 2:

                    System.out.print("Enter Account ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    BankAccount account;

                    if (choice == 1) {
                        account = new SavingsAccount(
                                id, name, balance);
                    } else {
                        account = new CurrentAccount(
                                id, name, balance);
                    }

                    dao.insertAccount(account);
                    break;

                case 3:

                    System.out.print("Enter Account ID: ");
                    int searchId = sc.nextInt();

                    BankAccount found =
                            dao.searchAccount(searchId);

                    dao.displayAccount(found);
                    break;

                case 4:

                    System.out.print("Enter Account ID: ");
                    int depositId = sc.nextInt();

                    System.out.print("Enter Deposit Amount: ");
                    double depositAmount = sc.nextDouble();

                    dao.deposit(depositId, depositAmount);
                    break;

                case 5:

                    System.out.print("Enter Account ID: ");
                    int withdrawId = sc.nextInt();

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdrawAmount = sc.nextDouble();

                    dao.withdraw(withdrawId, withdrawAmount);
                    break;

                case 6:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}