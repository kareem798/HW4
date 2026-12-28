package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public class Fighter extends myAbstractBattleship {
    private static final int BASE_COST = 2500;
    private static final int ENGINE_COST = 1000;

    public Fighter(String name, int commissionYear, float maximalSpeed,
            Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers, weapons);
    }

    @Override
    public int getAnnualMaintenanceCost() {
        return BASE_COST + getWeaponsMaintenanceCost()
                + (int) (ENGINE_COST * getMaximalSpeed());
    }
}