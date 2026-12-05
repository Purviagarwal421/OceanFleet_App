/*
 * UC5: Integrate User Interaction
 *
 * Problem Statement:
 * Create a console-based application to accept vessel
 * details, store vessel records, retrieve a vessel by ID,
 * and display vessels having the highest average speed.
 *
 * Sample Input:
 * 3
 * V001:Sea King:25.5:Cargo
 * V002:Ocean Star:18.0:Tanker
 * V003:Wave Rider:22.3:Cruise
 * V001
 *
 * Sample Output:
 * V001 | Sea King | Cargo | 25.5 knots
 * High performance vessels are
 * V001 | Sea King | Cargo | 25.5 knots
 */

import java.util.Scanner;
import java.util.List;

public class UserInterface {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        VesselUtil util = new VesselUtil();

        // Read the number of vessels
        System.out.println("Enter the number of vessels to be added");
        int n = Integer.parseInt(sc.nextLine());

        System.out.println("Enter vessel details");

        // Read and store vessel records
        for (int i = 0; i < n; i++) {

            String input = sc.nextLine();

            // Split the input using colon delimiter
            String[] details = input.split(":");

            String vesselId = details[0];
            String vesselName = details[1];
            double averageSpeed = Double.parseDouble(details[2]);
            String vesselType = details[3];

            // Create and store the Vessel object
            Vessel vessel = new Vessel(
                    vesselId, vesselName,
                    averageSpeed, vesselType);

            util.addVesselPerformance(vessel);
        }

        // Retrieve vessel using its ID
        System.out.println("Enter the Vessel Id to check speed");
        String searchId = sc.nextLine();

        Vessel result = util.getVesselById(searchId);

        // Display the search result
        if (result != null) {

            System.out.println(
                    result.getVesselId() + " | " +
                    result.getVesselName() + " | " +
                    result.getVesselType() + " | " +
                    result.getAverageSpeed() + " knots");

        } else {
            System.out.println("Vessel Id " + searchId + " not found");
        }

        // Retrieve all high-performance vessels
        List<Vessel> highPerformanceVessels =
                util.getHighPerformanceVessels();

        System.out.println("High performance vessels are");

        // Display vessels having the highest speed
        for (Vessel vessel : highPerformanceVessels) {

            System.out.println(
                    vessel.getVesselId() + " | " +
                    vessel.getVesselName() + " | " +
                    vessel.getVesselType() + " | " +
                    vessel.getAverageSpeed() + " knots");
        }

        sc.close();
    }
}
