/*
 * Name: Michelle Dzidzor Borlor-Boatrie
 * Student ID: 22494970
 * Question: Question 1 - Encapsulation
 */

public class MoMoWallet{
    private String ownerName;
    private final String phoneNumber;
    private String pin;
    private double balance;
    private double withdrawnToday;
    private int transactionCount;
    public static final double DAILY_LIMIT = 5000.0;

    public MoMoWallet(String ownerName, String phoneNumber, String pin){
        if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")){
            throw new IllegalArgumentException("Phone number must be exactly 10 digits starting with '0'.");
        }else if(pin == null || !pin.matches("\\d{4}")){
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        }else{
            this.ownerName = ownerName;
            this.phoneNumber = phoneNumber;
            this.pin = pin;
            this.balance = 0.0;
            this.withdrawnToday = 0.0;
            this.transactionCount = 0;
        }
    }
    public boolean deposit(double amount){
        if (amount <= 0){
            return false;
        }else{
            balance += amount;
            transactionCount++;
            return true;
        }
    }
    public boolean withdraw(double amount, String pin){ 
        if (!this.pin.equals(pin) || amount <= 0 || amount > balance || withdrawnToday + amount > DAILY_LIMIT){
            return false;
        }else{
            balance -= amount;
            withdrawnToday += amount;
            transactionCount ++;
            return true;
        }
    }
    public boolean transfer(MoMoWallet to, double amount, String pin){
        if (to == null || to == this){
            return false;
        }else{
            boolean status = this.withdraw(amount,pin);
            if (status){
                to.deposit(amount);
                return true;
            }
            return false;
        }
    }
    public boolean changePin(String oldPin, String newPin){
        if (!this.pin.equals(oldPin) || newPin == null || !newPin.matches("\\d{4}")){
            return false;
        }else{
            this.pin = newPin;
            return true;
        }
    }
    public String getOwnerName(){
        return ownerName;
    }
    public String getPhoneNumber(){
        return phoneNumber;
    }
    public double getBalance(){
        return balance;
    }
    public int getTransactionCount(){
        return transactionCount;
    }
    public String getMaskedPhone(){
        if (phoneNumber != null && phoneNumber.length() == 10){
            return phoneNumber.substring(0,3) + "****" + phoneNumber.substring(7);
        }else{
            return phoneNumber;
        }
    }
    @Override
    public String toString(){
        return String.format("%s (%s): GH¢ %.2f",ownerName, getMaskedPhone(), balance);
    }
    
}