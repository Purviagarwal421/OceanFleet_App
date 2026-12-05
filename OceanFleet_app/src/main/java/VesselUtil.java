/*
 * UC2: Store Vessel Records Using List
 * UC3: Retrieve Vessel by Vessel ID
 *
 * Problem Statement:
 * Store vessel objects in a List and retrieve
 * a particular vessel using its unique ID.
 * Return null if the vessel is not found.
 * Vessel ID comparison is case-sensitive.
 *
 * Sample Vessel Records:
 * V001:Sea King:25.5:Cargo
 * V002:Ocean Star:18.0:Tanker
 * V003:Wave Rider:22.3:Cruise
 *
 * Sample Input:
 * V002
 *
 * Expected Output in the console application:
 * V002 | Ocean Star | Tanker | 18.0 knots
 *
 * Sample Input:
 * V004
 *
 * Expected Output in the console application:
 * Vessel Id V004 not found
 */

import java.util.ArrayList;
import java.util.List;

public class VesselUtil {

    // Store vessel objects dynamically
    private List<Vessel> vesselList = new ArrayList<>();

    // Getter for vesselList
    public List<Vessel> getVesselList() {
        return vesselList;
    }

    // Setter for vesselList
    public void setVesselList(List<Vessel> vesselList) {
        this.vesselList = vesselList;
    }

    // UC2: Add a vessel to the list
    public void addVesselPerformance(Vessel vessel) {
        vesselList.add(vessel);
    }

    // UC3: Retrieve vessel using linear search
    public Vessel getVesselById(String vesselId) {

        // Traverse all vessel objects
        for (Vessel vessel : vesselList) {

            // Compare vessel IDs
            if (vessel.getVesselId().equals(vesselId)) {
                return vessel;
            }
        }

        // Return null if no matching vessel exists
        return null;
    }
}
