package com.group.libraryapp.Controller.calculator;

import com.group.libraryapp.dto.calculator.request.CalculatorAddRequest;
import com.group.libraryapp.dto.calculator.request.CalculatorMulityflyRequest;
import org.springframework.web.bind.annotation.*;

@RestController
public class CalculatorController {

    @GetMapping("/add") //
    public int addTwoNumbers(CalculatorAddRequest car){


        return car.getNum1()+ car.getNum2();
    }
    @PostMapping("/multiply")
    public int multiplyTwoNumbers(@RequestBody CalculatorMulityflyRequest cmf){
        return cmf.getNum1()+ cmf.getNum2();

    }
}
