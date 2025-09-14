
public class Main {
    public static void main(String[] args) {
        CarDirector director = new CarDirector();

        Car sportsCar = director.constructSportsCar();
        Car familyCar = director.constructFamilyCar();

        System.out.println(sportsCar);
        System.out.println(familyCar);
    }
}