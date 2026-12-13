package com.aneesh.student.di;

import org.springframework.stereotype.Service;

@Service("formalGreeter")
public class FormalGreeter implements Greeter {

    @Override
    public String greet(String name) {
        return "Good day, " + name + ". Welcome.";
    }
}
