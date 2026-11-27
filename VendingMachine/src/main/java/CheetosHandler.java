public class CheetosHandler extends SnackDispenseHandler {
    @Override
    public boolean canHandle(String snackName, Snack snack) {
        return "Cheetos".equalsIgnoreCase(snackName) && snack != null && snack.isAvailable();
    }
}