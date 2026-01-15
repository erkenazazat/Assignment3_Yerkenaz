public class Commuter {
    private String name;
    private int age;
    private String ticketType;

    public Commuter(String name, int age, String ticketType) {
        this.name = name;
        this.age = age;
        this.ticketType = ticketType;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
    public String getTicketType() { return ticketType; }

    @Override
    public String toString() {
        return "Name: " + name + ", Age: " + age + ", Ticket Type: " + ticketType;
    }
}
