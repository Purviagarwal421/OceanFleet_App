/*
 * UC2: Store Vessel Records Using List
 * UC3: Retrieve Vessel by Vessel ID
 * UC4: Identify High-Performance Vessels
 *
 * Problem Statement:
 * Store vessel objects in a List, retrieve vessels
 * using their IDs, and identify all vessels having
 * the highest average speed.
 *
 * Sample Vessel Records:
 * V001:Sea King:25.5:Cargo
 * V002:Ocean Star:18.0:Tanker
 * V003:Wave Rider:25.5:Cruise
 *
 * Expected Output:
 * High performance vessels are
 * V001 | Sea King | Cargo | 25.5 knots
 * V003 | Wave Rider | Cruise | 25.5 knots
 */

import java.util.ArrayList;
import java.util.List;

public class VesselUtil {

    // Store vessel objects dynamically
    private List<Vessel> vesselList = new ArrayList<>();

    public List<Vessel> getVesselList() {
        return vesselList;
    }

    public void setVesselList(List<Vessel> vesselList) {
        this.vesselList = vesselList;
    }

    // UC2: Add a vessel to the list
    public void addVesselPerformance(Vessel vessel) {
        vesselList.add(vessel);
    }

    // UC3: Retrieve vessel using linear search
    public Vessel getVesselById(String vesselId) {

        for (Vessel vessel : vesselList) {
            if (vessel.getVesselId().equals(vesselId)) {
                return vessel;
            }
        }

        return null;
    }

    // UC4: Identify all high-performance vessels
    public List<Vessel> getHighPerformanceVessels() {

        List<Vessel> highPerformanceVessels =
                new ArrayList<>();

        // Return an empty list if no vessels exist
        if (vesselList.isEmpty()) {
            return highPerformanceVessels;
        }

        double maxSpeed = vesselList.get(0).getAverageSpeed();

        // Find the maximum average speed
        for (Vessel vessel : vesselList) {
            if (vessel.getAverageSpeed() > maxSpeed) {
                maxSpeed = vessel.getAverageSpeed();
            }
        }

        // Collect all vessels having maximum speed
        for (Vessel vessel : vesselList) {
            if (vessel.getAverageSpeed() == maxSpeed) {
                highPerformanceVessels.add(vessel);
            }
        }

        return highPerformanceVessels;
    }
}
