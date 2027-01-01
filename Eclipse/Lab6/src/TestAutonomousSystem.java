abstract class AutonomousVehicle {
	double fuelEfficiency;
	double maxSpeed;
	String terrainType;
	abstract void adaptToTerrain();
	abstract public String computeTravelTime(double distance);
	@Override
	abstract public String toString();
}

public class TestAutonomousSystem {
	public static void main(String[] args) {
		AutonomousVehicle[] vehicles = new AutonomousVehicle[6];
// TODO: Instantiate two LandAutonomousVehicles (one for highway, one for off-road)
// TODO: Instantiate two WaterAutonomousVehicles (one for calm water, one for stormy seas)
// TODO: Instantiate two FlyingAutonomousVehicles (one for low altitude, one for high altitude)
		double distance = 1000; // Distance in km
		System.out.println("Comparing travel times for a 1000 km journey:");
		for (AutonomousVehicle v : vehicles) {
			v.adaptToTerrain();
			System.out.println(v);
			System.out.println("Travel Time: " + v.computeTravelTime(distance) + "hours\n");
		}
// TODO: Determine which vehicle reaches the destination the fastest.
	}
}