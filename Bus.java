public class Bus {
    private int id;
    private String model;
    private int busNumber;
    private int capacity;
    private String route;

    public Bus(int id, String model, int busNumber, int capacity, String route) {
        this.id = id;
        this.model = model;
        this.busNumber = busNumber;
        this.capacity = capacity;
        this.route = route;
    }

    // Геттеры и сеттеры
    public int getId() { return id; }
    public String getModel() { return model; }
    public int getBusNumber() { return busNumber; }
    public int getCapacity() { return capacity; }
    public String getRoute() { return route; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
}
