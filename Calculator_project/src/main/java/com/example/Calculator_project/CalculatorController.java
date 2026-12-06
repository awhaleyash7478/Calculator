package com.example.Calculator_project;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class CalculatorController {

    @GetMapping("/add")
    public double addNum(@RequestParam  double... num)
    {
        double sum=0.0;
        for(double no:num)
        {
            sum+=no;

        }
        return sum;
    }
    @GetMapping("/sub")
    public double subNum( @RequestParam  double... num)
    {
        double sum=0.0;
        for(double no:num)
        {
            sum-=no;

        }
        return sum;
    }
    @GetMapping("/mul")
    public double mulNum(@RequestParam  double... num)
    {
        double sum=0.0;
        for(double no:num)
        {
            sum*=no;

        }
        return sum;
    }
    @GetMapping("/div")
    public double divNum(@RequestParam  double... num)
    {
        double sum=0.0;


        for(double no:num)
        {
            if (no == 0) {
                throw new ArithmeticException("Cannot divide by zero");
            }
            sum/=no;

        }
        return sum;
    }


}
