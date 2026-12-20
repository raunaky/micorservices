package com.in28minutes.spring.learn_spring_framework.enterprise.example.business;

import com.in28minutes.spring.learn_spring_framework.enterprise.example.data.DataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;

@Component
public class BusinessService {

    private DataService dataservice;

    @Autowired
    public void setDataservice(DataService dataservice) {
        System.out.println("Setter Injection");
        this.dataservice = dataservice;
    }

    public long calculateSum(){
        List<Integer> data = dataservice.getData();
      return  data.stream().reduce(Integer::sum).get();
    };
}


