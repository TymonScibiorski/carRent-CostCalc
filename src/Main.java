public class Main {
    public static void main(String[] args) {
        Person[] people = new Person[2];
        people[0] = new Person("Alice", 50);
        people[1] = new Person("Bob", 10);

        Fare[] fares = new Fare[2];
        fares[0] = new Fare(2.09F, 19.99F, "arkana,hourly");
        fares[1] = new Fare(2.29F, 4.99F, "clio,kmRate");


        System.out.println(calculator.calculateCost(people, fares));
    }

//todo: add the option of wartezeit. This shouldn't be tided to any particular person
}