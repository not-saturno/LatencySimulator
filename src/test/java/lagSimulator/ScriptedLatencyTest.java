package lagSimulator;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ScriptedLatencyTest {

    @Test
    void repeatsTheScriptWhenThereAreMorePacketsThanValues() {
        LatencyModel model = new ScriptedLatency(new int[]{40, -100});

        List<Packet> result = model.packetFate(List.of("a", "b", "c"));

        assertEquals(40, result.get(2).delay());
    }
}
