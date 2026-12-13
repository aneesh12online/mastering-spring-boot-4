package com.aneesh.student.di;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class GreetingController {

    private final Greeter greeter;
    private final Greeter formalGreeter;

    public GreetingController(Greeter greeter,
                              @Qualifier("formalGreeter") Greeter formalGreeter) {
        this.greeter = greeter;
        this.formalGreeter = formalGreeter;
    }

    @GetMapping("/greet")
    public String greet(@RequestParam String name) {
        return greeter.greet(name);
    }

    @GetMapping("/greet/formal")
    public String greetFormally(@RequestParam String name) {
        return formalGreeter.greet(name);
    }
}
