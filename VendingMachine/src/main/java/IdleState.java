public class IdleState implements StateOfVendingMachine {
    @Override
    public void selectSnack(VendingMachine vendingMachine, String snackName) {
        Snack snack = vendingMachine.findSnack(snackName);

        if (snack == null) {
            System.out.println("Snack not found: " + snackName);
            return;
        }

        if (!snack.isAvailable()) {
            System.out.println(snack.getName() + " is out of stock.");
            return;
        }

        vendingMachine.setSelectedSnack(snack);
        vendingMachine.setState(new WaitingForMoneyState());
        System.out.println(snack.getName() + " selected. Price: $" + snack.getPrice());
    }

    @Override
    public void insertMoney(VendingMachine vendingMachine, double amount) {
        System.out.println("Please select a snack before inserting money.");
    }

    @Override
    public void dispenseSnack(VendingMachine vendingMachine) {
        System.out.println("Please select a snack first.");
    }

    @Override
    public void cancel(VendingMachine vendingMachine) {
        System.out.println("The vending machine is already idle.");
    }
}