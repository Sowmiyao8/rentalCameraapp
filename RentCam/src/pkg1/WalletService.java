package pkg1;
public class WalletService {
    public void viewBalance(User user) {
        System.out.println("Your current wallet balance: INR " + user.getWalletBalance());
    }
    public void addMoney(User user, double amount) {
        user.addMoney(amount);
        System.out.println("Wallet updated successfully! New balance: INR " + user.getWalletBalance());
    }
}