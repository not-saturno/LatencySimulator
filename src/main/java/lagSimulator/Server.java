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

    public void broadcastPacket(String data) {
        List<String> dataSources = new ArrayList<>();

        for(int i = 0; i < connectedClients.size(); i++) {
            dataSources.add(data);
        }

        List<Packet> fate = model.packetFate(dataSources);

        for(int i = 0; i < connectedClients.size(); i++) {
            Packet result = fate.get(i);

            if (result.delay() < 0) {
                System.out.println("The packet was lost during connection.");
                continue;
            }

            if (result.delay() > 100) {
                System.out.println("The packet was late during connection. Dropping it.");
                continue;
            }

            connectedClients.get(i).receivePacket(result);
        }
    }
}
