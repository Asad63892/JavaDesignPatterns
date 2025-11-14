public class MainFig3 {

    public static void main(String[] args) {

        // Creating companies with their respective employees
        Company gameDev = new Company(new GameDeveloper());
        Company outsourcing = new Company(new Designer());

        gameDev.performWork();
        outsourcing.performWork();
    }
}

/* ---------------------- EMPLOYEE INTERFACE ---------------------- */

interface Employee {
    void doWork();
}

/* ---------------------- EMPLOYEE TYPES ---------------------- */

class GameDeveloper implements Employee {
    @Override
    public void doWork() {
        System.out.println("Game Developer is developing a game...");
    }
}

class Designer implements Employee {
    @Override
    public void doWork() {
        System.out.println("Designer is creating UI/UX...");
    }
}

/* ---------------------- COMPANY CLASS ---------------------- */

class Company {
    private Employee employee;

    public Company(Employee employee) {
        this.employee = employee;
    }

    public void performWork() {
        employee.doWork();
    }
}
