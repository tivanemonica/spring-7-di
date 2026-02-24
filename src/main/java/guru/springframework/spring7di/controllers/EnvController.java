package guru.springframework.spring7di.controllers;

import guru.springframework.spring7di.services.EnvService;
import org.springframework.stereotype.Controller;

@Controller
public class EnvController {

    private final EnvService envService;

    public EnvController(EnvService envService) {
        this.envService = envService;
    }

    public String getEnv(){

        return "You are in " + envService.getEnv() + " Environment";
    }
}
