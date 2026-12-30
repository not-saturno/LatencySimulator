package lagSimulator;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomLatency implements LatencyModel {
    private final Random random;

    public RandomLatency(Random random) {
        this.random = random;
    }

    @Override
    public List<Packet> packetFate(List<String> source) {
        List<Packet> fates = new ArrayList<>();
        for (String data : source) {
            fates.add(new Packet(random.nextInt(-100, 150), data));
        }

        return fates;
    }
}
