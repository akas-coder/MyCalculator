package com.akash.SpringBootCalculator;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "index";
    }
    @PostMapping ("/calculate")
    public String calculate(@RequestParam  double num1, @RequestParam double num2, @RequestParam String operator,Model model){
        System.out.println("calculation called");
        double result=0;
        if(operator.equals("add")){
            result=num1+num2;
        }
        else if(operator.equals("sub")){
            result=num1-num2;
        }
        else if(operator.equals("mul")){
            result=num1*num2;
        }
        else{
            result= num1/num2;}

        model.addAttribute("result",result);
        return "index";
    }
}
