package pl.gatomek.flightradar.analyzer;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(
        properties = "cors.allowed-origins=http://localhost:5173"
)
class AnalyzerApplicationTests {

    @Test
    void contextLoads() {
    }

}
