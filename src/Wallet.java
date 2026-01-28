import java.util.ArrayList;

public class Wallet {
    String uuid;
    ArrayList<Tranzaction> tranzaction;
    ArrayList<Budget> budgets;

    public Wallet(String uuid) {
        this.uuid = uuid;
        this.tranzaction = new ArrayList<>();
        this.budgets = new ArrayList<>();
    }
    public double sumIncome(String uuidUser){
        double result = 0;

        return result;
    }
}
