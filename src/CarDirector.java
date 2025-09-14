
public class CarDirector {

    public Car constructSportsCar() {
        return new Car.Builder()
                .seats(2)
                .engine(new Engine("Sport Engine V8"))
                .gps()
                .tripComputer()
                .color("Red")
                .build();
    }

    public Car constructFamilyCar() {
        return new Car.Builder()
                .seats(5)
                .engine(new Engine("Economy Engine 1.6"))
                .gps()
                .color("White")
                .build();
    }
}