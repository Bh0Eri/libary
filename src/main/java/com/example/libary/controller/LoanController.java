package com.example.libary.controller;

import com.example.libary.dto.loan.LoanEntityDto;
import com.example.libary.entity.LoanEntity;
import com.example.libary.service.loan.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping("/create")
    public LoanEntityDto create(@RequestBody long user_id, @RequestBody LoanEntityDto dto){
        return loanService.createLoan(user_id, dto);
    }

    @GetMapping("/showAll")
    public List<LoanEntityDto> showAll(){
        return loanService.showAll();
    }

    @GetMapping("/show/{id}")
    public Optional<LoanEntity> showOne(@PathVariable long id){
        return loanService.showOne(id);
    }

    @GetMapping("/showUser/{user_id}")
    public List<LoanEntityDto> showUserId(long user_id){
        return loanService.showUserId(user_id);
    }

    @PostMapping("/update/{id}")
    public LoanEntityDto update(@PathVariable long id, @RequestBody LoanEntityDto dto){
        return loanService.update(id, dto);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable long id){
        loanService.delete(id);
    }


}
