
public final class Car {
    private final int seats;
    private final Engine engine;
    private final boolean hasGPS;
    private final boolean hasTripComputer;
    private final String color;

    private Car(Builder b) {
        this.seats = b.seats;
        this.engine = b.engine;
        this.hasGPS = b.hasGPS;
        this.hasTripComputer = b.hasTripComputer;
        this.color = b.color;
    }

    @Override
    public String toString() {
        return "Car{" +
                "seats=" + seats +
                ", engine=" + engine +
                ", hasGPS=" + hasGPS +
                ", hasTripComputer=" + hasTripComputer +
                ", color='" + color + '\'' +
                '}';
    }

    public static final class Builder {
        private int seats;
        private Engine engine;
        private boolean hasGPS;
        private boolean hasTripComputer;
        private String color = "Black"; // значение по умолчанию

        public Builder seats(int seats) {
            if (seats <= 0) throw new IllegalArgumentException("Seats must be > 0");
            this.seats = seats;
            return this;
        }

        public Builder engine(Engine engine) {
            if (engine == null) throw new IllegalArgumentException("Engine must not be null");
            this.engine = engine;
            return this;
        }


        public Builder gps() {
            this.hasGPS = true;
            return this;
        }

        public Builder tripComputer() {
            this.hasTripComputer = true;
            return this;
        }

        public Builder color(String color) {
            if (color == null || color.isBlank()) {
                throw new IllegalArgumentException("Color cannot be blank");
            }
            this.color = color.trim();
            return this;
        }

        public Car build() {
            if (engine == null) throw new IllegalStateException("Engine is required");
            if (seats == 0) throw new IllegalStateException("Seats must be set and > 0");
            return new Car(this);
        }
    }
}