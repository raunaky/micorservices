package com.in28minutes.rest.webservices.restfulwebservices.controller;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Locale;

@RestController
public class HelloWorldController {

    private MessageSource messageSource;

    public HelloWorldController(MessageSource message){
        this.messageSource = message;
    }

    @GetMapping("/hello")
    public String greet(){
        return "Welcome to REST APi development";
    }

    @GetMapping("/hello-world-bean")
    public HelloWorldBean helloWorldBean(){
        return new HelloWorldBean("Hello world from HelloWorldBean class");
    }

    @RequestMapping(method = RequestMethod.GET,path = "/hello-world")
    public String getMessage(){
        return "Hello World";

    }

    //Path Parameters
//     /user/{id}/todos/{id} => /user/2/todo/200

//    create a hello-world/path-variable/{name}

    @GetMapping("/hello-world/path-variable/{name}")
    public HelloWorldBean helloWorldPathVariable(@PathVariable String name){
        return new HelloWorldBean("Hello world from HelloWorldBean class :" + name);
    }

    @GetMapping(path="/hello-world-internationalized")
    public String helloWorldInternationalized(){
        Locale locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage("good.morning.message",null, "Default Message",locale);
//        return "Hello World V2";

    }
}
