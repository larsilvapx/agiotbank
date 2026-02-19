package com.lucianoarruda.agiotbank.controller;

import com.lucianoarruda.agiotbank.dto.CostumerLoanRequest;
import com.lucianoarruda.agiotbank.dto.CostumerLoanResponse;
import com.lucianoarruda.agiotbank.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoanController {
    private final LoanService loanService;

    public LoanController(LoanService loanService){
        this.loanService = loanService;
    }

    @PostMapping(value = "/costumer-loans")
    public ResponseEntity<CostumerLoanResponse > costumerLoans(@RequestBody @Valid CostumerLoanRequest loanRequest){

        var loanResponse =  loanService.checkLoanAvailability(loanRequest);

        return ResponseEntity.ok(loanResponse);
    }
}
