package pkg1;

import java.util.ArrayList;
import java.util.List;
public class User {
    private String username;
    private String password;
    private double walletBalance;
    private List<Integer> myCameras;  // stores IDs of user-owned cameras

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.walletBalance = 0.0;
        this.myCameras = new ArrayList<>();
    }

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public double getWalletBalance() { return walletBalance; }

    public void addMoney(double amount) { walletBalance += amount; }
    public boolean deduct(double amount) {
        if (walletBalance >= amount) {
            walletBalance -= amount;
            return true;
        }
        return false;
    }

    public void addCamera(int cameraId) {
        myCameras.add(cameraId);
    }

    public void removeCamera(int cameraId) {
        myCameras.remove(Integer.valueOf(cameraId));
    }

    public List<Integer> getMyCameras() {
        return myCameras;
    }
}