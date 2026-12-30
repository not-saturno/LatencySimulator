package lagSimulator;

public class Client {
    public void receivePacket(Packet packet) {
        System.out.println("Packet Received in " + packet.delay() +  ": " + packet.data());
    }
}
