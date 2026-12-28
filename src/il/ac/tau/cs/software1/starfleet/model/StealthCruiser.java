package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class StealthCruiser extends Fighter {
    private static final int CLOAKING_DEVICE_COST = 50;

    private static int numberOfStealthCruisers = 0;

    public StealthCruiser(String name, int commissionYear, float maximalSpeed,
            Set<CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers, weapons);
        numberOfStealthCruisers++;
    }

    public StealthCruiser(String name, int commissionYear, float maximalSpeed,
            Set<CrewMember> crewMembers) {
        this(name, commissionYear, maximalSpeed, crewMembers,
                new ArrayList<>(List.of(new Weapon("Laser Cannons", 10, 100))));
    }

    @Override
    public int getAnnualMaintenanceCost() {
        return super.getAnnualMaintenanceCost()
                + CLOAKING_DEVICE_COST * numberOfStealthCruisers;
    }
}