package com.example.demoUdemyP1.section3_6_springLooslyCoupled;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
public class AppConfig {

    @Bean
    public String myName(){
        return "Magdalena";
    }

    @Bean
    public int myAge(){
        return 40;
    }

    @Bean
    public Person person() {
        return new Person("Magdalena", 40);
    }


    @Bean(name="myAddress")
    public Address address() {
        return new Address("Karpvägen", "Lund", "Sweden", "22270");
    }

    @Bean(name="myAddress")
    @Qualifier("myAddressQualifier")
    public Address addressQualifier() {
        return new Address("Karpvägen", "Lund", "Sweden", "22270");
    }

    @Bean
    public Person personWithMethodCalls() {
        return new Person(myName(), myAge());
    }

    @Bean
    @Primary
    public PersonWithAddress personWithAddress() {
        //using beans defined in spring context by calling the methods
        return new PersonWithAddress(myName(), myAge(), address());
    }

    @Bean
    public PersonWithAddress personWithParametersFromOtherBean(String myName, int myAge, Address myAddress) {
        //using beans defined in spring context by  calling the BeanName as parameter
         return new PersonWithAddress(myName, myAge, myAddress);
     }

}