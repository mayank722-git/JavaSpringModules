package com.CodingSuttle.Mayank.Module1Introduction.imp;

import com.CodingSuttle.Mayank.Module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Component
//@Qualifier("SMSNotif")
//@ConditionalOnProperty(name = "notificationType", havingValue = "sms")//
public class SMSNotificationService implements NotificationService {
    @Override

    public void sendNotification(String message) {
        System.out.println("Sending SMS notification"+message);
    }
}
