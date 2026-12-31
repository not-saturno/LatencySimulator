package lagSimulator;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ServerTest {
    @Test
    void countEachPacketResultInTotals() {
        LatencyModel model = new ScriptedLatency(new int[]{40, 40, 40, -100, -100, 250});
        Server server = new Server(model);

        Client client1 = new Client();
        Client client2 = new Client();
        Client client3 = new Client();
        Client client4 = new Client();
        Client client5 = new Client();
        Client client6 = new Client();

        server.connectClient(client1);
        server.connectClient(client2);
        server.connectClient(client3);
        server.connectClient(client4);
        server.connectClient(client5);
        server.connectClient(client6);

        Totals totals = server.broadcastPacket("Hello, World");

        assertEquals(new Totals(3, 2, 1), totals);
    }
}
