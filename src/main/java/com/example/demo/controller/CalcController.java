package com.example.demo.controller;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
@Controller
public class CalcController {




        @GetMapping("/calc")
        public String calc() {
            return "calc";
        }

        @PostMapping("/calculate")
        public String calculate(
                @RequestParam double num1,
                @RequestParam double num2,
                @RequestParam String operation,
                Model model) {

            double result = switch (operation) {
                case "add" -> num1 + num2;
                case "subtract" -> num1 - num2;
                case "multiply" -> num1 * num2;
                case "divide" -> num1 / num2;
                default -> 0;
            };

            model.addAttribute("result", result);
            return "result";
        }




}
