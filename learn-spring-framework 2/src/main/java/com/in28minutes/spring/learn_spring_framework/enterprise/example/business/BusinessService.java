package com.in28minutes.spring.learn_spring_framework.enterprise.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class BusinessService {

    @Autowired
    private DataService dataservice;
    public long calculateSum(){
        List<Integer> data = dataservice.getData();
      return  data.stream().reduce(Integer::sum).get();
    };
}

@Component
class  DataService {
    public List<Integer> getData(){
        return Arrays.asList(10,20,30,40);
    }
}
