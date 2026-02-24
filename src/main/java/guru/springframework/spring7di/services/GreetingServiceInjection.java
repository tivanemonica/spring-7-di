package guru.springframework.spring7di.services;

import org.springframework.stereotype.Service;

@Service("setterGreetingBean")
public class GreetingServiceInjection implements GreetingService{

    @Override
    public String sayGreeting() {
        return "Hey I'm setting a Greeting!!";
    }
}
