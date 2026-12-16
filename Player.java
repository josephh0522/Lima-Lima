public class Player {

    String name;
    int balance;

    public Player(String name, int balance) {
        this.name = name;
        this.balance = balance;
    }

    public void displayInfo() {

        System.out.println();
        System.out.println(name.toUpperCase());
        System.out.println();
        System.out.println("PHP " + balance);
        System.out.println();

    }

}