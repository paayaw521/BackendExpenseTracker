package ExpenseTracker.Services;

public class Summary {
    private double totalIncome;
    private double totalExpense;
    private double netBalance;

    public Summary(double totalIncome, double totalExpense, double netBalance) {
        this.totalIncome = totalIncome;
        this.totalExpense = totalExpense;
        this.netBalance = totalIncome - totalExpense;
    }

    public double getTotalIncome() {
        return totalIncome;
    }
    public double getTotalExpense() {
        return totalExpense;
    }
    public double getNetBalance() {
        return netBalance;
    }
}
