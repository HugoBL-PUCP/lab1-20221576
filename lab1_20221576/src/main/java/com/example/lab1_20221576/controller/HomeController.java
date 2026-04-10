package com.example.lab1_20221576.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import com.example.lab1_20221576.entity.Dish;
import com.example.lab1_20221576.entity.Order;
import com.example.lab1_20221576.entity.OrderStatus;


@Controller
public class HomeController {

    @GetMapping("")
    public String index(){
        return "index";
    }
}
