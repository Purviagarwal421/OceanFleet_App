/*
 * UC2: Store Vessel Records Using List
 *
 * Problem Statement:
 * Store multiple Vessel objects using the Java
 * Collections Framework and provide a method
 * to add vessel performance records.
 *
 * Sample Vessel Records:
 * V001:Sea King:25.5:Cargo
 * V002:Ocean Star:18.0:Tanker
 * V003:Wave Rider:22.3:Cruise
 *
 * Expected Result:
 * All three vessel objects are stored in vesselList
 * in their insertion order.
 */

import java.util.ArrayList;
import java.util.List;

public class VesselUtil {

    // List to store vessel objects dynamically
    private List<Vessel> vesselList = new ArrayList<>();

    // Getter for vesselList
    public List<Vessel> getVesselList() {
        return vesselList;
    }

    // Setter for vesselList
    public void setVesselList(List<Vessel> vesselList) {
        this.vesselList = vesselList;
    }

    // Add a vessel object to the list
    public void addVesselPerformance(Vessel vessel) {
        vesselList.add(vessel);
    }
}
