package org.example.webservice_uppgifter_lektion_3;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CounterController {

    private final Counter counter;

    public CounterController() {

        this.counter = new Counter(1, 0);
    }

    @GetMapping("/counter")
    public Counter getCounter() {

        return counter;
    }
}
