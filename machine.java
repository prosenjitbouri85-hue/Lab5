import java.util.Scanner;

// Interface Motor
interface Motor {
    int capacity = 7;   // interface data member (public static final)

    void run();
    void consume();
}

// Class Machine implements Motor
class Machine implements Motor {

    int power;

    // Constructor with user input
    Machine(int power) {
        this.power = power;
    }

    public void run() {
        System.out.println("Washing machine is running...");
    }

    public void consume() {
        System.out.println("Power consumed: " + power + " units");
    }

    // Main method
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter power consumption value: ");
        int p = sc.nextInt();

        // Object creation
        Machine m = new Machine(p);

        // Calling methods
        m.run();
        m.consume();

        // Checking interface data member through object
        System.out.println("Motor capacity is: " + m.capacity + " kg");

        sc.close();
    }
}
