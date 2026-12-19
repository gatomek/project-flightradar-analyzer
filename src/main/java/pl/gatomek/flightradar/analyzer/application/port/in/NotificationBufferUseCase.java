package pl.gatomek.flightradar.analyzer.application.port.in;

import java.util.List;

public interface NotificationBufferUseCase {
    void setNotification(List<String> icaoList);

    List<String> getNotifications();
}
