public class DoritosHandler extends SnackDispenseHandler {
    @Override
    public boolean canHandle(String snackName, Snack snack) {
        return "Doritos".equalsIgnoreCase(snackName) && snack != null && snack.isAvailable();
    }
}