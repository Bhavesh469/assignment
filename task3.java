// Employee.java
interface Employee {
    void doWork();
}

// GameDeveloper.java
class GameDeveloper implements Employee {
    public void doWork() {
        System.out.println("Game Developer is developing a game...");
    }
}

// Designer.java
class Designer implements Employee {
    public void doWork() {
        System.out.println("Designer is creating UI/UX...");
    }
}

// Company.java
abstract class Company {
    abstract Employee getEmployee();
}

// GameDevCompany.java
class GameDevCompany extends Company {
    Employee getEmployee() {
        return new GameDeveloper();
    }
}

// OutsourcingCompany.java
class OutsourcingCompany extends Company {
    Employee getEmployee() {
        return new Designer();
    }
}

// MainFig3.java
public class task3 {
    public static void main(String[] args) {
        Company company1 = new GameDevCompany();
        company1.getEmployee().doWork();

        Company company2 = new OutsourcingCompany();
        company2.getEmployee().doWork();
    }
}
