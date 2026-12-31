package il.ac.tau.cs.software1.starfleet.model;

import java.util.Comparator;

public class myShipComparator implements Comparator<Spaceship> {
    @Override
    public int compare(Spaceship a, Spaceship b) {
        if (a.getFirePower() != b.getFirePower()) {
            return Integer.compare(b.getFirePower(), a.getFirePower());
        }
        if (a.getCommissionYear() != b.getCommissionYear()) {
            return Integer.compare(b.getCommissionYear(), a.getCommissionYear());
        }
        return a.getName().compareTo(b.getName());
    }
}