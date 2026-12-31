package lagSimulator;

import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class Server {
    private final LatencyModel model;
    private final List<Client> connectedClients = new ArrayList<>();

    public Server(LatencyModel model) {
        this.model = model;
    }

    public void connectClient(Client client) {
        connectedClients.add(client);
    }

    public Totals broadcastPacket(String data) {
        List<String> dataSources = new ArrayList<>();

        for(int i = 0; i < connectedClients.size(); i++) {
            dataSources.add(data);
        }

        List<Packet> fate = model.packetFate(dataSources);
        int onTime = 0;
        int late = 0;
        int lost = 0;

        for(int i = 0; i < connectedClients.size(); i++) {
            Packet result = fate.get(i);

            if (result.delay() < 0) {
                lost++;
                System.out.println("The packet was lost during connection.");
                continue;
            }

            if (result.delay() > 100) {
                late++;
                System.out.println("The packet was late during connection. Dropping it.");
                continue;
            }

            onTime++;
            connectedClients.get(i).receivePacket(result);
        }

        return new Totals(onTime, lost, late);
    }
}
