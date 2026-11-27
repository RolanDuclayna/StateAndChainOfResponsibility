public class SnickersHandler extends SnackDispenseHandler {
    @Override
    public boolean canHandle(String snackName, Snack snack) {
        return "Snickers".equalsIgnoreCase(snackName) && snack != null && snack.isAvailable();
    }
}