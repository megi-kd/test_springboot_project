package com.example.demoUdemyP1.section8_springDependencyInjection.test_example;


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class MongoDbDataService implements DataService {
    @Override
    public int[] retrieveData() {
        return new int[]{11,22,33,44,55};
    }
}
