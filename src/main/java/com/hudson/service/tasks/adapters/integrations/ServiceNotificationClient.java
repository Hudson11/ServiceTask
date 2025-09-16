package com.hudson.service.tasks.adapters.integrations;

import com.hudson.service.tasks.adapters.dtos.NotificationRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "service-notification")
public interface ServiceNotificationClient {

    @PostMapping("/notification")
    public void sendNotification(@RequestBody NotificationRequest notification);
}
