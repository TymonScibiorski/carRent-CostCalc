public class Person {
    int kmAdded;
    String name;

    public Person(String name, int kmAdded){
        this.kmAdded = kmAdded;
        this.name = name;
    }

    public int getKmAdded() {
        return kmAdded;
    }

    public void setKmAdded(int kmAdded) {
        this.kmAdded = kmAdded;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Person{" +
                "kmAdded=" + kmAdded +
                ", name='" + name + '\'' +
                '}';
    }
}
