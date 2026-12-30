package lagSimulator;

import java.util.List;

public interface LatencyModel {
    List<Packet> packetFate(List<String> source);
}
