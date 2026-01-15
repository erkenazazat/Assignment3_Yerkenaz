import java.sql.*;
import java.util.List;

public class Main {
    private static final String URL = "jdbc:postgresql://localhost:5432/public_transport";
    private static final String USER = "postgres";
    private static final String PASSWORD = "2008";

    public static void main(String[] args) {
        TransportService cityService = new TransportService(1, "Global Transit Solutions");

        Bus bus1 = new Bus(1, "Mersedes", 10, 60, "Route A");
        Bus bus2 = new Bus(2, "BMW", 25, 40, "Route B");
        cityService.addBus(bus1);
        cityService.addBus(bus2);

        Commuter c1 = new Commuter("Alem", 19, "Student");
        Commuter c2 = new Commuter("Dana", 28, "Monthly");

        saveTransportService(cityService);
        saveCommuters(List.of(c1, c2));

        readTransportService();
        readBuses();
        readCommuters();

        bus2.setCapacity(50);
        updateBus(bus2);

        deleteCommuter("Alem");

        System.out.println("\nAfter updates:");
        readBuses();
        readCommuters();
    }


    private static void saveTransportService(TransportService service) {
        String sqlService = "INSERT INTO TransportService (service_id, service_name) VALUES (?, ?) ON CONFLICT (service_id) DO NOTHING";
        String sqlBus = "INSERT INTO Bus (bus_id, model, bus_number, capacity, route, service_id) VALUES (?, ?, ?, ?, ?, ?) ON CONFLICT (bus_id) DO NOTHING";

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {

            PreparedStatement psService = conn.prepareStatement(sqlService);
            psService.setInt(1, service.getServiceId());
            psService.setString(2, service.getServiceName());
            psService.executeUpdate();

            PreparedStatement psBus = conn.prepareStatement(sqlBus);
            for (Bus b : service.getBuses()) {
                psBus.setInt(1, b.getId());
                psBus.setString(2, b.getModel());
                psBus.setInt(3, b.getBusNumber());
                psBus.setInt(4, b.getCapacity());
                psBus.setString(5, b.getRoute());
                psBus.setInt(6, service.getServiceId());
                psBus.executeUpdate();
            }

            System.out.println("\nTransportService and buses saved to DB.");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void saveCommuters(List<Commuter> commuters) {
        String sql = "INSERT INTO Commuter (name, age, ticket_type) VALUES (?, ?, ?)";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            PreparedStatement ps = conn.prepareStatement(sql);
            for (Commuter c : commuters) {
                ps.setString(1, c.getName());
                ps.setInt(2, c.getAge());
                ps.setString(3, c.getTicketType());
                ps.executeUpdate();
            }
            System.out.println("Commuters saved to DB.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void readTransportService() {
        String sql = "SELECT * FROM TransportService";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nTransport Services in DB:");
            while (rs.next()) {
                System.out.println(
                        "ID: " + rs.getInt("service_id") +
                                ", Name: " + rs.getString("service_name")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void readBuses() {
        String sql = "SELECT * FROM Bus";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nBuses in DB:");
            while (rs.next()) {
                System.out.println(
                        "Bus #" + rs.getInt("bus_number") +
                                ", Model: " + rs.getString("model") +
                                ", Capacity: " + rs.getInt("capacity") +
                                ", Route: " + rs.getString("route") +
                                ", Service ID: " + rs.getInt("service_id")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void readCommuters() {
        String sql = "SELECT * FROM Commuter";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            System.out.println("\nCommuters in DB:");
            while (rs.next()) {
                System.out.println(
                        "Name: " + rs.getString("name") +
                                ", Age: " + rs.getInt("age") +
                                ", Ticket Type: " + rs.getString("ticket_type")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void updateBus(Bus b) {
        String sql = "UPDATE Bus SET capacity = ? WHERE bus_id = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, b.getCapacity());
            ps.setInt(2, b.getId());
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static void deleteCommuter(String name) {
        String sql = "DELETE FROM Commuter WHERE name = ?";
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
