package com.first;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class CalculatorController {
    private final CalculatorService cs;

    @Autowired
    public CalculatorController(CalculatorService cs) {
        this.cs = cs;
    }
    
    @GetMapping("/")
    public String home() {
        return "index";  // looks for index.html inside templates
    }

    // handle request from form
    @GetMapping("/result")
    public String calculate(@RequestParam("num1") double n1,
                            @RequestParam("num2") double n2,
                            @RequestParam("operation") String op,
                            Model m) {
        
        double res = 0;
        switch (op) {
            case "add": 
                res = cs.add(n1, n2);
                break;
            case "subtract": 
                res = cs.sub(n1, n2);
                break;
            case "multiply": 
                res = cs.mul(n1, n2);
                break;
            case "divide": 
                res = cs.div(n1, n2);
                break;
        }

        m.addAttribute("result", res);
        return "result"; 
    }
}
