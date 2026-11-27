public abstract class SnackDispenseHandler {
    private SnackDispenseHandler nextHandler;

    public void setNextHandler(SnackDispenseHandler nextHandler) { this.nextHandler = nextHandler; }

    public boolean handleRequest(VendingMachine vendingMachine, String snackName) {
        Snack snack = vendingMachine.findSnack(snackName);

        if (canHandle(snackName, snack)) {
            snack.decreaseQuantity();
            return true;
        }

        if (nextHandler != null) return nextHandler.handleRequest(vendingMachine, snackName);
        return false;
    }

    protected abstract boolean canHandle(String snackName, Snack snack);
}