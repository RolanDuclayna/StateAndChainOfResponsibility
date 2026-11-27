public class VendingMachineDriver {
    public static void main(String[] args) {
        VendingMachine vendingMachine = new VendingMachine();

        vendingMachine.addSnack(new Snack("Coke", 1.50, 2));
        vendingMachine.addSnack(new Snack("Pepsi", 1.50, 2));
        vendingMachine.addSnack(new Snack("Cheetos", 1.25, 2));
        vendingMachine.addSnack(new Snack("Doritos", 1.75, 2));
        vendingMachine.addSnack(new Snack("KitKat", 1.00, 2));
        vendingMachine.addSnack(new Snack("Snickers", 1.25, 1));

        System.out.println("Coke: insufficient money, then exact payment");
        vendingMachine.selectSnack("Coke");
        vendingMachine.insertMoney(1.00);
        vendingMachine.insertMoney(0.50);

        System.out.println("\nPepsi: payment with change");
        vendingMachine.selectSnack("Pepsi");
        vendingMachine.insertMoney(2.00);

        System.out.println("\nCheetos: cancelled transaction");
        vendingMachine.selectSnack("Cheetos");
        vendingMachine.insertMoney(1.00);
        vendingMachine.cancel();

        System.out.println("\nSnickers: quantity reaches zero");
        vendingMachine.selectSnack("Snickers");
        vendingMachine.insertMoney(1.25);

        vendingMachine.selectSnack("Snickers");

        System.out.println("\nRemaining snacks");
        vendingMachine.selectSnack("Doritos");
        vendingMachine.insertMoney(2.00);

        vendingMachine.selectSnack("KitKat");
        vendingMachine.insertMoney(1.00);
    }
}