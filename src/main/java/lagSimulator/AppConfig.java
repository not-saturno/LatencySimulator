package lagSimulator;

import org.springframework.context.annotation.*;

import java.util.Random;

@Configuration
@ComponentScan
public class AppConfig {
    @Bean
    @Profile("test")
    public LatencyModel scriptedLatency() {
        return new ScriptedLatency(new int[]{40, 40, -100, 250, 40});
    }

    @Bean
    @Profile("main")
    public LatencyModel randomLatency() {
        return new RandomLatency(random());
    }

    @Bean
    public Random random() {
        return new Random();
    }
}
