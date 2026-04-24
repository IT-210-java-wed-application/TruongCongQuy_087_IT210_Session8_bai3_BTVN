package com.re.ss8.bai3.controller;


import com.re.ss8.bai3.dto.WithdrawRequestDto;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class WithdrawController {


    @GetMapping("/withdraw")
    public String showWithdrawForm(Model model) {
        model.addAttribute("withdrawRequest", new WithdrawRequestDto());
        return "withdraw-form";
    }


    @PostMapping("/withdraw")
    public String processWithdraw(
            @Valid @ModelAttribute("withdrawRequest") WithdrawRequestDto requestDto,
            BindingResult bindingResult,
            Model model
    ) {

        if (bindingResult.hasErrors()) {
            return "withdraw-form";
        }



        return "redirect:/withdraw-success";
    }
}