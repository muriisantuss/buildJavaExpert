public class House {
    public static void main(String[] args) {
        HousePlan house = new HousePlan();

        house.numberOfBathrooms = 2;
        house.numberOfRooms = 2;
        house.metreage = 70;
        house.material = "Brick";
        house.color = "Red";

        house.build();
        house.paint();
    }
}
