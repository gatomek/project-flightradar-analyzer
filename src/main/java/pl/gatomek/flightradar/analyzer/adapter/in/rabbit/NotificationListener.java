package pl.gatomek.flightradar.analyzer.adapter.in.rabbit;

import lombok.RequiredArgsConstructor;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import pl.gatomek.flightradar.analyzer.application.port.in.NotificationBufferUseCase;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

@RequiredArgsConstructor
@Component
public class NotificationListener {
    private static final String INPUT_QUEUE_NAME = "LOGGER_TO_ANALYZER";

    private final NotificationBufferUseCase notificationBufferUseCase;

    @RabbitListener(queues = INPUT_QUEUE_NAME)
    public void receiveMessage(Message message) {
        byte[] body = message.getBody();
        String notification = new String(body, StandardCharsets.UTF_8);
        String[] icaos = notification.split(",");
        List<String> icaoList = Arrays.asList(icaos);
        notificationBufferUseCase.setNotification(icaoList);
    }
}
