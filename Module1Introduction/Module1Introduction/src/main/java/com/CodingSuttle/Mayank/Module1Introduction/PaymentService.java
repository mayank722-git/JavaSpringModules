package com.CodingSuttle.Mayank.Module1Introduction;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;


@Component
public class PaymentService {


    public void pay()
    {
        System.out.println("payment service is called");
    }
@PostConstruct
    public void afterInit()
    {
        System.out.println("after init is called");
    }
    @PreDestroy
    public void brforeDestroy()
    {
        System.out.println("brforeDestroy is called");
    }
}
