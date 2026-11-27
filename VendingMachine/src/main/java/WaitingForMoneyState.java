public class WaitingForMoneyState implements StateOfVendingMachine {
    @Override
    public void selectSnack(VendingMachine vendingMachine, String snackName) {
        System.out.println("A snack is already selected.");
    }

    @Override
    public void insertMoney(VendingMachine vendingMachine, double amount) {
        if (amount <= 0) {
            System.out.println("Inserted amount must be greater than zero.");
            return;
        }

        vendingMachine.addInsertedMoney(amount);
        System.out.println("Inserted: $" + amount + " | Total: $" + vendingMachine.getInsertedMoney());

        if (vendingMachine.getInsertedMoney() >= vendingMachine.getSelectedSnack().getPrice()) {
            vendingMachine.setState(new DispensingState());
            vendingMachine.dispenseSnack();
        } else {
            double remaining = vendingMachine.getSelectedSnack().getPrice() - vendingMachine.getInsertedMoney();
            System.out.println("Please insert $" + remaining + " more.");
        }
    }

    @Override
    public void dispenseSnack(VendingMachine vendingMachine) {
        System.out.println("Not enough money to dispense the snack.");
    }

    @Override
    public void cancel(VendingMachine vendingMachine) {
        vendingMachine.returnInsertedMoney();
        vendingMachine.clearTransaction();
        vendingMachine.setState(new IdleState());
        System.out.println("Transaction cancelled.");
    }
}