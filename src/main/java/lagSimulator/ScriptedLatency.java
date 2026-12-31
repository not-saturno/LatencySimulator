package lagSimulator;

import java.util.ArrayList;
import java.util.List;

public class ScriptedLatency implements LatencyModel{
    private final int[] latencies;

    public ScriptedLatency(int[] latencies) {
        this.latencies = latencies;
    }

    @Override
    public List<Packet> packetFate(List<String> source) {
        List<Packet> fates = new ArrayList<>();

        for(int i = 0; i < source.size(); i++) {
            fates.add(new Packet(latencies[i + 1 % source.size()], source.get(i)));
        }

        return fates;
    }
}
