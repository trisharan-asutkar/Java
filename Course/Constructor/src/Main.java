public class Main {

    public static void main(String[] args) {

        //constructor chaining
        BankAccount ba = new BankAccount();

        //constructor overloading
//        BankAccount ba = new BankAccount("73461298",737.43,"trisha","trish@2007",342626);

        System.out.println(ba.getaccountNumber());
        System.out.println(ba.getbalance());
//        ba.setAccountNumber("18377123");
//        ba.setBalance(5000);
//        ba.setEmail("trisharan@2007");
//        ba.setCustomerName("Bob");
//        ba.setPhoneNumber(223937737);
        ba.deposit(100);
        ba.withdraw(100);
    }
}
