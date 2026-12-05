public class Classroom {
    private String number;
    private int capacity;
    private boolean hasProjector;

    public Classroom(String number, int capacity, boolean hasProjector) {
        this.number = number;
        this.capacity = capacity;
        this.hasProjector = hasProjector;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isHasProjector() {
        return hasProjector;
    }

    public void setHasProjector(boolean hasProjector) {
        this.hasProjector = hasProjector;
    }

    @Override
    public String toString() {
        return "Classroom{number='" + number + "', capacity=" + capacity +
                ", hasProjector=" + hasProjector + "}";
    }
}