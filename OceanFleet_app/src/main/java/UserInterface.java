/*
 * UC6: Refactor Using OOPS Principles
 *
 * Problem Statement:
 * Refactor the OceanFleet application using encapsulation,
 * abstraction, modularity, reusability and the Single
 * Responsibility Principle.
 *
 * Sample Input:
 * 3
 * V001:Sea King:25.5:Cargo
 * V002:Ocean Star:18.0:Tanker
 * V003:Wave Rider:25.5:Cruise
 * V004
 *
 * Sample Output:
 * Vessel Id V004 not found
 * High performance vessels are
 * V001 | Sea King | Cargo | 25.5 knots
 * V003 | Wave Rider | Cruise | 25.5 knots
 */

import java.util.Scanner;
import java.util.List;

public class UserInterface {

    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            VesselUtil util = new VesselUtil();

            // Store vessel records
            readVesselRecords(sc, util);

            // Search for a vessel
            searchVessel(sc, util);

            // Display high-performance vessels
            displayHighPerformanceVessels(util);
        }
    }

    // Read vessel records from the user
    private static void readVesselRecords(
            Scanner sc, VesselUtil util) {

        System.out.println(
                "Enter the number of vessels to be added");

        int n = Integer.parseInt(sc.nextLine());

        System.out.println("Enter vessel details");

        for (int i = 0; i < n; i++) {

            Vessel vessel = parseVessel(sc.nextLine());

            util.addVesselPerformance(vessel);
        }
    }

    // Convert colon-separated input into a Vessel object
    private static Vessel parseVessel(String input) {

        String[] details = input.split(":");

        return new Vessel(
                details[0],
                details[1],
                Double.parseDouble(details[2]),
                details[3]);
    }

    // Search and display a vessel using its ID
    private static void searchVessel(
            Scanner sc, VesselUtil util) {

        System.out.println(
                "Enter the Vessel Id to check speed");

        String vesselId = sc.nextLine();

        Vessel vessel = util.getVesselById(vesselId);

        if (vessel == null) {
            System.out.println(
                    "Vessel Id " + vesselId + " not found");
        } else {
            displayVessel(vessel);
        }
    }

    // Retrieve and display all high-performance vessels
    private static void displayHighPerformanceVessels(
            VesselUtil util) {

        List<Vessel> vessels =
                util.getHighPerformanceVessels();

        System.out.println("High performance vessels are");

        for (Vessel vessel : vessels) {
            displayVessel(vessel);
        }
    }

    // Reusable method to display vessel details
    private static void displayVessel(Vessel vessel) {

        System.out.println(
                vessel.getVesselId() + " | " +
                vessel.getVesselName() + " | " +
                vessel.getVesselType() + " | " +
                vessel.getAverageSpeed() + " knots");
    }
}
