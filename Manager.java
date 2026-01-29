import java.util.Scanner;

// Interface
interface Salary {
    void earnings();
    void deductions();
    void bonus();
}

// Manager class (does not implement bonus())
abstract class Manager implements Salary {

    double basic;

    Manager(double basic) {
        this.basic = basic;
    }

    // Earnings = basic + DA + HRA
    public void earnings() {
        double da = 0.80 * basic;
        double hra = 0.15 * basic;
        double totalEarnings = basic + da + hra;
        System.out.println("Earnings: " + totalEarnings);
    }

    // Deductions = PF
    public void deductions() {
        double pf = 0.12 * basic;
        System.out.println("Deductions (PF): " + pf);
    }
}

// Substaff class
class Substaff extends Manager {

    Substaff(double basic) {
        super(basic);
    }

    // Implementing bonus()
    public void bonus() {
        double bonus = 0.50 * basic;
        System.out.println("Bonus: " + bonus);
    }
}

// Main class
class ManagerTest {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter basic salary: ");
        double basicSalary = sc.nextDouble();

        Substaff s = new Substaff(basicSalary);

        s.earnings();
        s.deductions();
        s.bonus();
    }
}
