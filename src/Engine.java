
public final class Engine {
    private final String type;

    public Engine(String type) {
        if (type == null || type.isBlank()) {
            throw new IllegalArgumentException("Engine type cannot be empty");
        }
        this.type = type.trim();
    }

    @Override
    public String toString() {
        return type;
    }
}