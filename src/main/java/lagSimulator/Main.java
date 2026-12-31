package lagSimulator;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
    public static void main(String[] args) {
        Client client1 = new Client();
        Client client2 = new Client();
        Client client3 = new Client();
        Client client4 = new Client();
        Client client5 = new Client();

        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
        Server server = context.getBean(Server.class);
        server.connectClient(client1);
        server.connectClient(client2);
        server.connectClient(client3);
        server.connectClient(client4);
        server.connectClient(client5);
        Totals total = server.broadcastPacket("Hello World!");
        System.out.println("Result: " + total);
        System.out.println("REPEATING...");
        total = server.broadcastPacket("Hello, World!");
        System.out.println("Result: " + total);

        context.close();
    }
}
