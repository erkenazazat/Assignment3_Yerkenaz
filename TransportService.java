import java.util.ArrayList;
import java.util.List;

public class TransportService {
    private int serviceId;
    private String serviceName;
    private List<Bus> buses;

    public TransportService(int serviceId, String serviceName) {
        this.serviceId = serviceId;
        this.serviceName = serviceName;
        this.buses = new ArrayList<>();
    }

    public void addBus(Bus bus) {
        buses.add(bus);
    }

    public List<Bus> getBuses() {
        return buses;
    }

    public int getServiceId() { return serviceId; }
    public String getServiceName() { return serviceName; }

    @Override
    public String toString() {
        return "Service: " + serviceName + " (ID: " + serviceId + ")";
    }
}
