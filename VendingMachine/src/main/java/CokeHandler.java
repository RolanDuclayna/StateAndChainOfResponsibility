public class CokeHandler extends SnackDispenseHandler {
    @Override
    protected boolean canHandle(String snackName, Snack snack) {
        return "Coke".equalsIgnoreCase(snackName) && snack != null && snack.isAvailable();
    }
}