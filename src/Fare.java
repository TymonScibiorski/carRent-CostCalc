public class Fare {
    float perKm;
    float upFront;
    float stop;
    String name;

    public Fare(float perKm, float upFront, String name) {
        this.perKm = perKm;
        this.upFront = upFront;
        this.name = name;
    }

    public Fare(float perKm, float upFront, float stop, String name) {
        this.perKm = perKm;
        this.upFront = upFront;
        this.stop = stop;
        this.name = name;
    }

    public float getPerKm() {
        return perKm;
    }

    public void setPerKm(float perKm) {
        this.perKm = perKm;
    }

    public float getUpFront() {
        return upFront;
    }

    public void setUpFront(float upFront) {
        this.upFront = upFront;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Fare{" +
                "perKm=" + perKm +
                ", upFront=" + upFront +
                ", name='" + name + '\'' +
                '}';
    }

    public float getCost(int km){
        return perKm*km+upFront;
    }
}
