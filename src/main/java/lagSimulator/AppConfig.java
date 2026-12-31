package lagSimulator;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

import java.util.Random;

@Configuration
@ComponentScan
public class AppConfig {
    @Bean
    public LatencyModel scriptedLatency() {
        return new ScriptedLatency(new int[]{40, 40, -100, 250, 40});
    }

    @Bean
    @Primary
    public LatencyModel randomLatency() {
        return new RandomLatency(random());
    }

    @Bean
    public Random random() {
        return new Random();
    }
}
