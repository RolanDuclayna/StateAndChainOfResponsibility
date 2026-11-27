public class KitKatHandler extends SnackDispenseHandler {
    @Override
    public boolean canHandle(String snackName, Snack snack) {
        return "KitKat".equalsIgnoreCase(snackName) && snack != null && snack.isAvailable();
    }
}