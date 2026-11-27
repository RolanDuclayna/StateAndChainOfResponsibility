public class DispensingState implements StateOfVendingMachine {
    @Override
    public void selectSnack(VendingMachine vendingMachine, String snackName) {
        System.out.println("The vending machine is dispensing a snack.");
    }

    @Override
    public void insertMoney(VendingMachine vendingMachine, double amount) {
        System.out.println("Please wait until the current transaction is complete.");
    }

    @Override
    public void dispenseSnack(VendingMachine vendingMachine) {
        boolean dispensed = vendingMachine.getSnackDispenser().handleRequest(vendingMachine, vendingMachine.getSelectedSnack().getName());

        if (dispensed) {
            double change = vendingMachine.getInsertedMoney() - vendingMachine.getSelectedSnack().getPrice();
            System.out.println("Dispensed: " + vendingMachine.getSelectedSnack().getName());
            System.out.println("Change returned: $" + change);
        } else {
            System.out.println("Unable to dispense " + vendingMachine.getSelectedSnack().getName() + ".");
            vendingMachine.returnInsertedMoney();
        }

        vendingMachine.clearTransaction();
        vendingMachine.setState(new IdleState());
    }

    @Override
    public void cancel(VendingMachine vendingMachine) {
        System.out.println("The snack is already being dispensed.");
    }
}