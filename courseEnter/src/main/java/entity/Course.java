package entity;

public class Course {

    private int id;
    private String name;
    private int maxSeats;

    public Course() {}

    public Course(String name, int maxSeats) {
        this.name = name;
        this.maxSeats = maxSeats;
    }

    public Course(int id, String name, int maxSeats) {
        this.id = id;
        this.name = name;
        this.maxSeats = maxSeats;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getMaxSeats() { return maxSeats; }
    public void setMaxSeats(int maxSeats) { this.maxSeats = maxSeats; }
}