package com.CodingSuttle.Mayank.Module1Introduction.imp;

import com.CodingSuttle.Mayank.Module1Introduction.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

//@Primary
@Component
//@Qualifier("emailNotif")
//@ConditionalOnProperty (name = "notificationType", havingValue = "email")
public class EmailNotificationService implements NotificationService {


    @Override

    public void sendNotification(String message) {
        System.out.println("Sending Email notification"+message);
    }
}
