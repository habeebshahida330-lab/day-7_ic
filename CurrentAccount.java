public class CurrentAccount extends BankAccount {

    public CurrentAccount(int accountId, String customerName,
                          double balance) {

        super(accountId, customerName, balance);
    }

    @Override
    public double calculateInterest() {
        return 0;
    }

    @Override
    public String getAccountType() {
        return "Current";
    }
}