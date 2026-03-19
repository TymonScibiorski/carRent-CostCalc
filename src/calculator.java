import java.util.Dictionary;
import java.util.Hashtable;

public class calculator {
    public static Dictionary<String, Float> calculateCost(Person[] persons, Fare[] fares) {
        return fareCost(getKm(persons), fares);
    }

    private static int getKm(Person[] persons) {
        int km = 0;
        for (Person person : persons) {
            km += person.getKmAdded();
        }
        return km;
    }

    private static Dictionary<String, Float> fareCost(int km, Fare[] fares) {
        Dictionary<String, Float> fareCost = new Hashtable<>();
        for (Fare fare : fares) {
            fareCost.put(fare.getName(), fare.getCost(km));
        }
        return fareCost;
    }
}
