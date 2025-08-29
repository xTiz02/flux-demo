package org.prd.demo.controller;

import org.prd.demo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.reactive.result.view.Rendering;
import org.thymeleaf.spring6.context.webflux.IReactiveDataDriverContextVariable;
import org.thymeleaf.spring6.context.webflux.ReactiveDataDriverContextVariable;
import reactor.core.publisher.Mono;

@Controller
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping({"/"})
    public Mono<Rendering> list(){
        return Mono.just(Rendering.view("index")
                .modelAttribute("employees", employeeService.getAll())
                .build());
    }

    @GetMapping({"/list"})
    public String listFlux(Model modelo){
        var reactiveList =
                new ReactiveDataDriverContextVariable(employeeService.getAll(), 1);
        modelo.addAttribute("employees", reactiveList);
        return "index";
    }
}