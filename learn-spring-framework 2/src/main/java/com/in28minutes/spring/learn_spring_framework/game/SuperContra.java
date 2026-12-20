package com.in28minutes.spring.learn_spring_framework.game;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class SuperContra implements GamingConsole{
    public void up(){
        System.out.println("super contra game up");
    }

    public void down(){
        System.out.println("super contra game down ");
    }

    public void left(){
        System.out.println("super contra game left");
    }

    public void right(){
        System.out.println("super contra game right");
    }
}
