package com.CodingSuttle.Mayank.Module1Introduction;

import com.CodingSuttle.Mayank.Module1Introduction.imp.EmailNotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;
import java.util.Map;

@SpringBootApplication
public class Module1IntroductionApplication implements CommandLineRunner {

//@Autowired
//PaymentService paymentService1;

//
//	@Autowired
//	PaymentService paymentService2;
//@Autowired
//NotificationService notificationService; // Autowired Dependency injection

// final NotificationService notificationService;
//
//	public Module1IntroductionApplication(NotificationService notificationService) {
//		this.notificationService = notificationService; //Constructor Dependency Injection
//	}
	@Autowired
Map<String, NotificationService> notificationServicesMap=new HashMap<>();
	public static void main(String[] args) {


		SpringApplication.run(Module1IntroductionApplication.class, args);
		//System.out.println("checking git");

	}

	@Override
	public void run(String... args) throws Exception {
//paymentService1.pay();
//paymentService2.pay();
//		System.out.println(paymentService1.hashCode())
//		System.out.println(paymentService2.hashCode());
		// notificationService1 = new EmailNotificationService();
		for (var notificationService : notificationServicesMap.entrySet()) {
			System.out.println(notificationService.getKey());
			notificationService.getValue().sendNotification("...Hello");
		}



	}
}
