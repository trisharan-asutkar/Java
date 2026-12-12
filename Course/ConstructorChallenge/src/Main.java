public class Main {
    public static void main(String[] args) {
        Customer bob = new Customer("Ayush","1000000","asutkarayush233@gmail.com");

        System.out.println( bob.getName());
        System.out.println(bob.getCreditLimit());
        System.out.println(bob.getEmail());

        Customer cust = new Customer();
        System.out.println(cust.getName());
        System.out.println(cust.getCreditLimit());
        System.out.println(cust.getEmail());

        Customer third = new Customer("trisharan","trisharan@gmail.com");
        System.out.println(third.getName());
        System.out.println(third.getCreditLimit());
        System.out.println(third.getEmail());

    }
}
