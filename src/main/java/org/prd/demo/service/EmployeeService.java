package org.prd.demo.service;

import org.prd.demo.model.Employee;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.Arrays;

@Service
public class EmployeeService {

    public Flux<Employee> getAll() {

        return Flux.fromIterable(Arrays.asList(
                new Employee(1, "John", "Doe"),
                new Employee(2, "Jane", "Doe"),
                new Employee(3, "John", "Smith"),
                new Employee(4, "Jane", "Smith"),
                new Employee(5, "John", "Brown"),
                new Employee(6, "Jane", "Brown"),
                new Employee(7, "John", "Johnson"),
                new Employee(8, "Jane", "Johnson"),
                new Employee(9, "John", "Williams"),
                new Employee(10, "Jane", "Williams")
        )).delayElements(Duration.ofSeconds(1));
    }
}