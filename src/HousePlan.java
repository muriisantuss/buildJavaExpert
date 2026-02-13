public class HousePlan {
    int metreage;
    int numberOfRooms;
    int numberOfBathrooms;
    String color;
    String material;

    public void build() {
        System.out.println("=== Building house === ");
        System.out.println("Meteage: " + metreage);
        System.out.println("Number of Rooms: " + numberOfRooms);
        System.out.println("Number of Bathrooms: " + numberOfBathrooms);
        System.out.println("Material: " + material);
        System.out.println();
    }

    public void paint() {
        System.out.println("Color: " + color);
        System.out.println("The house was painted " + color);

    }

}
