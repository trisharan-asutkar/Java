public class BankAccount {

    private String accountNumber;
    private double balance;
    private String customerName;
    private String email;
    private int phoneNumber;

    //constructor Chaining
    public BankAccount() {
        this("76328",749.32,"teiwe","teuwiw@123",39228);
        System.out.println("Empty constructor called");
    }

    // Constructor Overloading

//   public BankAccount() {
//      System.out.println("Empty constructor called");
//     }

    public BankAccount(String accountNumber,double balance,String customerName,String email,int phoneNumber) {
      System.out.println("Account Constructor called with parameters");
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.customerName = customerName;
        this.email = email;
        this.phoneNumber = phoneNumber;
    }
    public String  getaccountNumber() {
        return accountNumber;
    }

    public double  getbalance() {
        return balance;
    }

    public String  getcustomerName() {
        return customerName;
    }

    public String  getemail() {
        return email;
    }

    public int getPhoneNumber() {
        return phoneNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPhoneNumber(int phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void withdraw(double withdrawalAmount) {
        if(balance - withdrawalAmount  < 0 ) {
            System.out.println("Insufficient balance");
            System.out.println("Your balance is "+this.balance);
        } else {
            balance -= withdrawalAmount;
            System.out.println("remaining balance $ "+ this.balance);
        }
    }

    public void deposit(double depositAmount) {
        balance += depositAmount;
        System.out.println("New Balance is " + this.balance);
    }
}
