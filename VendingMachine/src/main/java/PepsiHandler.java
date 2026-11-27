public class PepsiHandler extends SnackDispenseHandler {
    @Override
    public boolean canHandle(String snackName, Snack snack) {
        return "Pepsi".equalsIgnoreCase(snackName) && snack != null && snack.isAvailable();
    }
}