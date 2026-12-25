/*
 * Name: CKylie Christabel Eyram Dzokoto
 * Student ID: 22467527
 * Question 2: Inheritance - test program
 */

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] fleet = new Vehicle[6];

        fleet[0] = new Trotro("GR-1254-24", 10, 3.50, "Lapaz - Madina");
        fleet[1] = new Taxi("GE-4521-93", 2.00, true);
        fleet[2] = new Taxi("GT-7788-82", 2.00, false);
        fleet[3] = new IntercityBus("GR-9780-24", 55, 12.00, "VIP Jeoun");
        fleet[4] = new VipBus("GR-2591-24", 30, 12.00, "STC", true);
        fleet[5] = new VipBus("GR-2882-24", 30, 12.00, "STC", false);

        double km = 20.0;

        System.out.println("Fares for a " + km + " km trip:");
        for (int i = 0; i < fleet.length; i++) {
            Vehicle currentVehicle = fleet[i];
            System.out.println(currentVehicle.getDetails());
            System.out.println("Fare: GHS " + currentVehicle.calculateFare(km));
        }
    }
}
