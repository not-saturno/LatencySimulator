package lagSimulator;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppConfigTest {

    AnnotationConfigApplicationContext context;

    @BeforeEach
    void init() {
        context = new AnnotationConfigApplicationContext();
        context.getEnvironment().setActiveProfiles("test");
        context.register(AppConfig.class);
        context.refresh();
    }

    @Test
    void usesScriptedLatencyInTestProfile() {
        Client client1 = new Client();
        Client client2 = new Client();
        Client client3 = new Client();
        Client client4 = new Client();
        Client client5 = new Client();
        Server server = context.getBean(Server.class);
        server.connectClient(client1);
        server.connectClient(client2);
        server.connectClient(client3);
        server.connectClient(client4);
        server.connectClient(client5);

        Totals totals = server.broadcastPacket("Hello!");

        assertEquals(new Totals(3, 1, 1), totals);
    }

    @AfterEach
    void end() {
        context.close();
    }
}
