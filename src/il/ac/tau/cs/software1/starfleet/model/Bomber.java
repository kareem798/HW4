package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public class Bomber extends myAbstractBattleship {
	private static final int BASE_COST = 5000;
	private static final int FULL_PRICE_PARTS = 10;

	private int numberOfTechnicians;

	public Bomber(String name, int commissionYear, float maximalSpeed,
			Set<CrewMember> crewMembers, List<Weapon> weapons, int numberOfTechnicians) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);
		this.numberOfTechnicians = numberOfTechnicians;
	}

	public int getNumberOfTechnicians() {
		return numberOfTechnicians;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_COST + getWeaponsMaintenanceCost()
				* (FULL_PRICE_PARTS - numberOfTechnicians) / FULL_PRICE_PARTS;
	}

	@Override
	public String toString() {
		return super.toString()
				+ "\n\tNumberOfTechnicians=" + numberOfTechnicians;
	}
}